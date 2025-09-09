package com.MySchedule.demo.controller.auth;

import com.MySchedule.demo.dto.request.auth.LoginRequest;
import com.MySchedule.demo.dto.request.auth.LogoutRequest;
import com.MySchedule.demo.dto.request.auth.RefreshTokenRequest;
import com.MySchedule.demo.dto.request.auth.RegisterRequest;
import com.MySchedule.demo.dto.response.auth.LoginResponse;
import com.MySchedule.demo.dto.response.auth.RefreshTokenResponse;
import com.MySchedule.demo.dto.response.auth.UserInfoResponse;
import com.MySchedule.demo.service.auth.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest loginRequest) {
        return authService.login(loginRequest);
    }

    @PostMapping("/register")
    public void register(@RequestBody @Valid RegisterRequest registerRequest) {
        authService.register(registerRequest);
    }

    @PostMapping("/refresh")
    public RefreshTokenResponse refreshToken(@RequestBody @Valid RefreshTokenRequest refreshTokenRequest) {
        return authService.refreshToken(refreshTokenRequest);
    }

    //Todo -> dùng luôn AuthenticationPrincipal để lấy thông tin người dùng
    @GetMapping("/me")
    public UserInfoResponse getCurrentUser() {
        return authService.getCurrentUserInfo();
    }

    @PostMapping("/logout")
    public ResponseEntity<Object> logout(@RequestBody @Valid LogoutRequest logoutRequest) {
        authService.logout(logoutRequest);
        return ResponseEntity.ok().body(Map.of("message", "Đăng xuất thành công"));
    }
}

