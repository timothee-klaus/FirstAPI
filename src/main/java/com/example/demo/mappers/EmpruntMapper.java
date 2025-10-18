package com.example.demo.mappers;

import com.example.demo.dto.request.EmpruntRequest;
import com.example.demo.dto.response.EmpruntResponse;
import com.example.demo.models.Emprunt;
import com.example.demo.models.User;
import com.example.demo.models.Livre;

public class EmpruntMapper {
    public static EmpruntResponse toResponse(Emprunt emprunt) {
        return new EmpruntResponse(
                emprunt.getId(),
                emprunt.getLivre().getTitre(),
                emprunt.getLecteur().getNom(),
                emprunt.getDateEmprunt(),
                emprunt.getDateRetour(),
                emprunt.getDateRetourEffectif());
    }

    public static EmpruntRequest toRequest(Emprunt emprunt) {
        return new EmpruntRequest(
                emprunt.getLivre().getId(),
                emprunt.getLecteur().getId(),
                emprunt.getDateEmprunt(),
                emprunt.getDateRetour(),
                emprunt.getDateRetourEffectif());
    }

    public static Emprunt requestToModel(EmpruntRequest request, Livre livre, User lecteur) {
        Emprunt emprunt = new Emprunt();
        emprunt.setLivre(livre);
        emprunt.setLecteur(lecteur);
        emprunt.setDateEmprunt(request.dateEmprunt());
        emprunt.setDateRetour(request.dateRetour());
        emprunt.setDateRetourEffectif(request.dateRetourEffectif());
        return emprunt;
    }



}
