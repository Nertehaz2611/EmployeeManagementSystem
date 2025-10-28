package com.example.employeemanagement.controller;

import com.example.employeemanagement.service.UtilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @Autowired
    private UtilityService utilityService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/generate-code")
    public String generateCode() {
        return utilityService.generateEmployeeCode(1);
    }

    @GetMapping("/format-name")
    public String formatName(String name) {
        return utilityService.formatName(name);
    }

    @GetMapping("/encode-password")
    public String encodePassword(String rawPassword) {
        return passwordEncoder.encode(rawPassword);
    }
}
