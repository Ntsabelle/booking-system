// src/main/java/com/example/bookingsystem/controller/AdminController.java

package com.example.bookingsystem.controller;

import com.example.bookingsystem.config.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Controller for admin authentication endpoints.
 * Handles admin login and JWT token generation.
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    /**
     * Authenticates the admin using a password and returns a JWT token if successful.
     * @param body request body containing the password
     * @return JWT token if authentication succeeds, error otherwise
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String password = body.get("password"); // Extract password from request

        // Check if the provided password matches the expected admin password
        if ("supersecret".equals(password)) {
            // Generate JWT token for admin
            String token = JwtUtil.generateToken("admin");
            // Return token in response body
            return ResponseEntity.ok(Map.of("token", token));
        } else {
            // Return unauthorized status if password is incorrect
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid password");
        }
    }
}