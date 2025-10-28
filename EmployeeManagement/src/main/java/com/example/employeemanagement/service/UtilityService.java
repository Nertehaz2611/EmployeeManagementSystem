package com.example.employeemanagement.service;

import org.springframework.stereotype.Service;

@Service
public class UtilityService {
    public String generateEmployeeCode(int id) {
        return "EMP" + String.format("%04d", id);
    }

    public String formatName(String name) {
        if (name == null || name.isEmpty()) return name;
        String[] parts = name.split(" ");
        StringBuilder formatted = new StringBuilder();
        for (String part : parts) {
            formatted.append(part.substring(0, 1).toUpperCase())
                    .append(part.substring(1).toLowerCase())
                    .append(" ");
        }
        return formatted.toString().trim();
    }
}
