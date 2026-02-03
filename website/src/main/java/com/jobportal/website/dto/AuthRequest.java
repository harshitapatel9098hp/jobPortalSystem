package com.jobportal.website.dto;
import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
}
