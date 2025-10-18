package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.request.LivreRequest;
import com.example.demo.dto.response.LivreResponse;
import com.example.demo.mappers.LivreMapper;
import com.example.demo.models.Livre;
import com.example.demo.repository.LivreRepository;

@Service
public class LivreService {
    @Autowired
    private LivreRepository livreRepository;

    /*
     * On peut aussi utiliser un constructeur pour l'injection de dépendance
     * public LivreService(LivreRepository livreRepository) {
     * this.livreRepository = livreRepository;
     * }
     */

    // Ajout d'un Livre
    public LivreResponse addBook(LivreRequest livreRequest) {

        // Création de l'entité proprement dit
        Livre livre = LivreMapper.requestToModel(livreRequest);

        /*
         * ============== 1ere méthode (moins propre) - Sans mapper ==============
         * // Récupération des données du DTO et mapping
         * livre.setTitre(livreRequest.titre());
         * livre.setAuteur(livreRequest.auteur());
         * livre.setDatePublication(livreRequest.datePublication());
         * livre.setIsbn(livreRequest.isbn());
         * livre.setDisponible(true);
         */

        // Sauvegarde de l'entité en base de données
        livreRepository.save(livre);

        // Retour du DTO de réponse
        return LivreMapper.toResponse(livre);
    }

    // Récupération d'un Livre par son ID
    public LivreResponse getBookById(int idLivre) {
        Livre livre = livreRepository.findById(idLivre)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Aucun livre trouvé avec l'ID " + idLivre));

        return LivreMapper.toResponse(livre);
    }

    // Récupération de tous les Livres
    public List<LivreResponse> getAllBooks() {
        List<Livre> livres = livreRepository.findAll();
        return livres.stream().map(
                livre -> LivreMapper.toResponse(livre))
                .toList();
    }

    // Modification des informations d'un Livre
    public LivreResponse updateBook(LivreRequest livreRequest) {
        Livre livreMisAJour = livreRepository.save(LivreMapper.requestToModel(livreRequest));
        return LivreMapper.toResponse(livreMisAJour);
    }

    // Suppression d'un Livre par son ID
    public void deleteBook(int idLivre) {
        livreRepository.deleteById(idLivre);
    }
}
