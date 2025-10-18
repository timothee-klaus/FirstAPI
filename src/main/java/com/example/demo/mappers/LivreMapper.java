package com.example.demo.mappers;

import com.example.demo.dto.request.LivreRequest;
import com.example.demo.dto.response.LivreResponse;
import com.example.demo.models.Livre;

public class LivreMapper {
    public static LivreResponse toResponse(Livre livre) {
        return new LivreResponse(
                livre.getId(),
                livre.getTitre(),
                livre.getAuteur(),
                livre.getIsbn(),
                livre.getDatePublication(),
                livre.isDisponible());
    }

    public static LivreRequest toRequest(Livre livre) {
        return new LivreRequest(
                livre.getTitre(),
                livre.getAuteur(),
                livre.getIsbn(),
                livre.getDatePublication());
    }

    public static Livre requestToModel(LivreRequest livreRequest) {
        Livre livre = new Livre();
        livre.setTitre(livreRequest.titre());
        livre.setAuteur(livreRequest.auteur());
        livre.setIsbn(livreRequest.isbn());
        livre.setDatePublication(livreRequest.datePublication());
        livre.setDisponible(true);
        return livre;
    }

    public static Livre responseToModel(LivreResponse livreResponse) {
        Livre livre = new Livre();
        livre.setTitre(livreResponse.titre());
        livre.setAuteur(livreResponse.auteur());
        livre.setIsbn(livreResponse.isbn());
        livre.setDatePublication(livreResponse.datePublication());
        livre.setDisponible(true);
        return livre;
    }
}
