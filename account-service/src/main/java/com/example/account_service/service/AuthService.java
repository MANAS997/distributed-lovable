package com.example.account_service.service;

import com.example.account_service.dto.auth.AuthResponse;
import com.example.account_service.dto.auth.LoginRequest;
import com.example.account_service.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
