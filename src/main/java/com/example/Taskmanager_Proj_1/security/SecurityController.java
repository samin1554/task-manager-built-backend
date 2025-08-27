package com.example.Taskmanager_Proj_1.security;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/security")
public class SecurityController {

    @GetMapping("/login")
    public String open(){
        return "Login Page - OPEN";
    }

    @GetMapping("/test")
    public String authenticated(){
        return "Authenticated endpoint - AUTHENTICATED";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String adminOnly(){
        return "Admin only area - RESTRICTED";
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/user")
    public String userAccess(){
        return "User area - USER ACCESS";
    }
}

