package com.example.studentgradetracker.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/test")
public class TestController {
    
    @GetMapping("/public")
    public Map<String, String> allAccess() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Public content - no authentication required");
        return response;
    }
    
    @GetMapping("/user")
    public Map<String, String> userAccess() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "User content - authentication required");
        return response;
    }
}