package com.hirezy.job.dto.response;

import java.time.LocalDateTime;

import com.hirezy.job.domain.UserRole;
import com.hirezy.job.domain.UserStatus;

import lombok.Data;

@Data
public class UserResponse {
    
    private String id;
    private String email;
    private String fullName;
    private String phone;
    private String profileImage;
    private UserRole role;
    private UserStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastLogin;
    private LocalDateTime suspendedAt;
    private LocalDateTime deletedAt;
}