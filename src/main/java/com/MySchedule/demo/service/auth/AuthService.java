package com.MySchedule.demo.service.auth;

import com.MySchedule.demo.dto.request.auth.LoginRequest;
import com.MySchedule.demo.dto.request.auth.LogoutRequest;
import com.MySchedule.demo.dto.request.auth.RefreshTokenRequest;
import com.MySchedule.demo.dto.request.auth.RegisterRequest;
import com.MySchedule.demo.dto.response.auth.LoginResponse;
import com.MySchedule.demo.dto.response.auth.RefreshTokenResponse;
import com.MySchedule.demo.dto.response.auth.UserInfoResponse;


public interface AuthService {
    void register(RegisterRequest request);
    LoginResponse login(LoginRequest loginRequest);
    RefreshTokenResponse refreshToken(RefreshTokenRequest refreshTokenRequest);
    UserInfoResponse getCurrentUserInfo();
    void logout(LogoutRequest logoutRequest);
}

