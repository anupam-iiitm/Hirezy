package com.hirezy.job.service;

import com.hirezy.job.payload.AuthResponse;
import com.hirezy.job.payload.LoginRequest;
import com.hirezy.job.payload.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest req);
    AuthResponse login(LoginRequest req);
}
