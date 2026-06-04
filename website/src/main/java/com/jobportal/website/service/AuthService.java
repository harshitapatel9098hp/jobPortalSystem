package com.jobportal.website.service;

import com.jobportal.website.dto.AuthResponse;
import com.jobportal.website.dto.LoginRequest;
import com.jobportal.website.dto.RegisterRequest;



public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}