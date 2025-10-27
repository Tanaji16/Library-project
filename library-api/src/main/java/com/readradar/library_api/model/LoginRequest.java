package com.readradar.library_api.model;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String role;
    private String otp;
}