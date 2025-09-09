package com.MySchedule.demo.service.auth.impl;



import com.MySchedule.demo.dto.request.auth.LoginRequest;
import com.MySchedule.demo.dto.request.auth.LogoutRequest;
import com.MySchedule.demo.dto.request.auth.RefreshTokenRequest;
import com.MySchedule.demo.dto.request.auth.RegisterRequest;
import com.MySchedule.demo.dto.response.auth.LoginResponse;
import com.MySchedule.demo.dto.response.auth.RefreshTokenResponse;
import com.MySchedule.demo.dto.response.auth.UserInfoResponse;
import com.MySchedule.demo.entity.RefreshToken;
import com.MySchedule.demo.entity.User;
import com.MySchedule.demo.entity.security.CustomUserDetails;
import com.MySchedule.demo.exception.TokenRefreshException;
import com.MySchedule.demo.repository.UserRepository;
import com.MySchedule.demo.service.auth.AuthService;
import com.MySchedule.demo.service.auth.CustomUserDetailService;
import com.MySchedule.demo.service.auth.RefreshTokenService;
import com.MySchedule.demo.utils.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {
    PasswordEncoder passwordEncoder;
    AuthenticationManager authenticationManager;
    private UserRepository userRepository;
    private CustomUserDetailService customUserDetailService;
    private JwtUtil jwtUtil;
    private RefreshTokenService refreshTokenService;
    @Override
    public void register(RegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);
    }
    @Override
    public LoginResponse login(LoginRequest request) {

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        final CustomUserDetails userDetails = customUserDetailService.loadUserByUsername(request.getUsername());
        final String jwt = jwtUtil.generateToken(userDetails);
        var refreshToken = refreshTokenService.createRefreshToken(userDetails.getId());
        return new LoginResponse(jwt, refreshToken.getToken());
    }

    @Override
    public RefreshTokenResponse refreshToken(RefreshTokenRequest refreshTokenRequest) {
        String requestRefreshToken = refreshTokenRequest.getRefreshToken();

        return refreshTokenService.findByToken(requestRefreshToken)
                .map(refreshTokenService::verifyExpiration)
                .map(RefreshToken::getUser)
                .map(user -> {
                    CustomUserDetails userDetails = customUserDetailService.loadUserByUsername(user.getUsername());
                    String newAccessToken = jwtUtil.generateToken(userDetails);

                    // Giữ lại refresh token cũ nếu còn hạn dài, hoặc tạo mới nếu gần hết hạn
                    // Ở đây đơn giản là giữ nguyên refresh token cũ
                    return new RefreshTokenResponse(newAccessToken, requestRefreshToken);
                })
                .orElseThrow(() -> new TokenRefreshException(requestRefreshToken,
                        "Refresh token không tồn tại trong hệ thống!"));
    }

    @Override
    public UserInfoResponse getCurrentUserInfo() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        return UserInfoResponse.builder()
                .id(userDetails.getId())
                .email(userDetails.getEmail())
                .name(userDetails.getName())
                .roles(roles)
                .build();
    }

    @Override
    public void logout(LogoutRequest logoutRequest) {
        if (logoutRequest.isLogoutFromAllDevices()) {
            // Lấy thông tin user hiện tại từ SecurityContext
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

            // Xóa tất cả refresh token của user này
            refreshTokenService.deleteByUserId(userDetails.getId());
        } else {
            // Chỉ xóa token hiện tại
            refreshTokenService.deleteByToken(logoutRequest.getRefreshToken());
        }

        // Xóa context bảo mật hiện tại
        SecurityContextHolder.clearContext();
    }
}
