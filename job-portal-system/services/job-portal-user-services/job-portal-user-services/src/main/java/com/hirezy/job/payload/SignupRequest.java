package com.hirezy.job.payload;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SignupRequest {
    
    @NotBlank(message="full name is mandatory")
    private String fullName;

    @NotBlank(message="email is mandatory")
    @Email(message="Email should be valid")
    private String email;

    @NotBlank(message="password is mandatory")
    private String password;

    @NotBlank(message="role is mandatory")
    private String role;

    private String phone;
}
