package com.shinobi.auth_service.service;


import com.shinobi.auth_service.dto.request.LoginRequest;
import com.shinobi.auth_service.dto.request.LogoutRequest;
import com.shinobi.auth_service.dto.request.RefreshRequest;
import com.shinobi.auth_service.dto.request.RegisterRequest;
import com.shinobi.auth_service.dto.response.LoginResponse;
import com.shinobi.auth_service.dto.response.RegisterResponse;

public interface AuthService {

    RegisterResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    LoginResponse refresh(RefreshRequest request);

    void logout(LogoutRequest request);
}