package com.example.demo.dto.response;

import java.time.LocalDate;

public record LivreResponse(
        int id,
        String titre,
        String auteur,
        String isbn,
        LocalDate datePublication,
        boolean disponible // Juste pour l'indentation 🤧
) {

}
