package com.example.demo.dto.response;

import java.time.LocalDate;

public record EmpruntResponse(
    int id,
    String titreLivre,
    String nomLecteur,
    LocalDate dateEmprunt,
    LocalDate dateRetour,
    LocalDate dateRetourEffectif
) {

}
