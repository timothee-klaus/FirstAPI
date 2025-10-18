package com.example.demo.dto.request;

import com.example.demo.enums.Role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(

    @NotBlank(message = "Le nom ne doit pas être vide")
    @Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères")
    String nom,

    @NotBlank(message = "L'email ne doit pas être vide")
    @Size(max = 50, message = "L'email ne doit pas dépasser 50 caractères")
    String email,

    @NotBlank(message = "Le mot de passe ne doit pas être vide")
    @Size(min = 8, message = "Le mot de passe doit contenir au moins 8 caractères")
    String password,

    Role role,

    @NotBlank(message = "Le numéro ne doit pas être vide")
    @Size(min = 8, message = "Le numéro caractères")
    String telephone
) {
}
