package com.hirezy.job.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hirezy.job.domain.UserRole;

@RestController
public class HomeController {
    
    @GetMapping("/")
    public String home() {
        return "Job Portal User Services------"+UserRole.ROLE_JOB_SEEKER;
    }
}