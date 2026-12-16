package com.hirezy.job.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class LoginRequest {
    
    @NotBlank(message="email is mandatory")
    @Size(min = 3, max = 255)
    private String email;

    @NotBlank(message="password is mandatory")
    @Size(min = 3, max = 255)
    private String password;

}
