package com.example.LovableApplication.service;

import com.example.LovableApplication.dto.auth.AuthResponse;
import com.example.LovableApplication.dto.auth.LoginRequest;
import com.example.LovableApplication.dto.auth.SignupRequest;

public interface AuthService {
     AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
