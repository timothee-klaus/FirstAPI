package com.example.demo.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public record EmpruntRequest(

        @NotNull(message = "L'id du livre est obligatoire") int idLivre,

        @NotNull(message = "L'id du lecteur est obligatoire") int idLecteur,

        @NotNull(message = "La date d'emprunt est obligatoire") LocalDate dateEmprunt,

        @NotNull(message = "La date de retour prévue est obligatoire") LocalDate dateRetour,

        LocalDate dateRetourEffectif) {
}
