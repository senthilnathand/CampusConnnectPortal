package com.campusconnect.application.auth.service;

import com.campusconnect.application.auth.dto.AuthResponse;
import com.campusconnect.application.auth.dto.LoginRequest;
import com.campusconnect.application.auth.dto.RefreshTokenRequest;
import com.campusconnect.application.auth.dto.RegisterRequest;
import com.campusconnect.shared.api.ApiResponse;

public interface AuthService {

    ApiResponse<AuthResponse> register(RegisterRequest request);

    ApiResponse<AuthResponse> login(LoginRequest request);

    ApiResponse<AuthResponse> refreshToken(RefreshTokenRequest request);

    ApiResponse<Void> logout(String username);
}
