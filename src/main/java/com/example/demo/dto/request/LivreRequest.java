package com.example.demo.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LivreRequest(

        @NotBlank(message = "Le titre ne peut pas être vide") @Size(max = 50, message = "Le titre ne peut pas dépasser 50 caractères") String titre,

        @NotBlank(message = "Le nom de l'auteur est obligatoire") @Size(max = 50, message = "Le nom de l'auteur ne peut pas dépasser 50 caractères") String auteur,

        @NotBlank(message = "L'ISBN est obligatoire") @Size(max = 20, message = "L'ISBN ne peut pas dépasser 20 caractères") String isbn,

        @NotNull(message = "La date de publication est obligatoire") LocalDate datePublication // Formt: YYYY-MM-DD
) {

}
