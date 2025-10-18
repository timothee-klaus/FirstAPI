package com.example.demo.dto.response;

import com.example.demo.enums.Role;

public record UserResponse(
    int id,
    String nom,
    String email,
    String telephone,
    Role role
) {
    
}
