package com.hirezy.job.payload;

import com.hirezy.job.dto.response.UserResponse;

public class AuthResponse {
    private String jwt;
    private String message;
    private String title;
    private UserResponse user;

    public AuthResponse(String jwt, String message, String title, UserResponse user) {
        this.jwt = jwt;
        this.message = message;
        this.title = title;
        this.user = user;
    }

    
    
}
