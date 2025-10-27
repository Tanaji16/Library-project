
package com.readradar.library_api.controller;

import com.readradar.library_api.model.LoginRequest;
import com.readradar.library_api.model.User;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://127.0.0.1:5500") 
public class AuthController {
    @PostMapping("/otp")
    public ResponseEntity<Map<String, String>> sendOtp(@RequestBody LoginRequest request) {
        // In a real application, this would use a service to generate an OTP 
        // and send it via email to the address in request.getEmail().
        
        // For development, we simulate success and tell the user the mock OTP is '1234'.
        String mockOtp = "1234"; 
        
        return ResponseEntity.ok(Map.of(
            "message", "OTP sent successfully to " + request.getEmail(),
            // CRITICAL: We pass the mock OTP back to the frontend for easy testing
            "otp", mockOtp 
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody LoginRequest request) {
        // In a real app: Service validates OTP, fetches user from DB, generates JWT.
        
        // Simulation: If OTP is 1234, return a mock user profile.
        if (request.getOtp() == null || !request.getOtp().equals("1234")) {
            return ResponseEntity.badRequest().build(); 
        }

        User user = new User(
            101L, 
            request.getEmail(), 
            request.getRole(), 
            "Tanaji " + request.getRole(), 
            "LIB101"
        );
        return ResponseEntity.ok(user);
    }
}