package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.dto.request.EmpruntRequest;
import com.example.demo.dto.response.EmpruntResponse;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.mappers.EmpruntMapper;
import com.example.demo.models.Emprunt;
import com.example.demo.models.Livre;
import com.example.demo.models.User;
import com.example.demo.repository.EmpruntRepository;
import com.example.demo.repository.LivreRepository;
import com.example.demo.repository.UserRepository;

@Service
public class EmpruntService {
    @Autowired
    private EmpruntRepository empruntRepository;
    @Autowired
    private LivreRepository livreRepository;
    @Autowired
    private UserRepository userRepository;

    // Ajout d'un emprunt
    public EmpruntResponse addEmprunt(@RequestBody EmpruntRequest empruntRequest) {

        // Récupération d'un Livre grâce au repository
        Livre livre = livreRepository.findById(empruntRequest.idLivre())
                .orElseThrow(() -> new ResourceNotFoundException("Livre non trouvé"));
        // Pareil pour le Lecteur
        User user = userRepository.findById(empruntRequest.idLecteur())
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé"));

        // Création de l'objet à persister et persistence
        Emprunt emprunt = EmpruntMapper.requestToModel(empruntRequest, livre, user);
        empruntRepository.save(emprunt);

        // Création du DTO de réponse
        EmpruntResponse empruntResponse = EmpruntMapper.toResponse(emprunt);

        // Mise à jour de la disponibilité du livre emprunté
        livre.setDisponible(false);
        livreRepository.save(livre);

        // Et Retour à l'utilisateur
        return empruntResponse;
    }

    // Récupération d'un emprunt par son ID
    public EmpruntResponse getEmpruntById(int idEmprunt) {
        Emprunt emprunt = empruntRepository.findById(idEmprunt)
                .orElseThrow(() -> new RuntimeException("Emprunt non trouvé"));
        return EmpruntMapper.toResponse(emprunt);
    }

    public List<EmpruntResponse> getAllEmpruntByUserId(int idUser) {
        List<Emprunt> emprunts = empruntRepository.findAllByLecteur_Id(idUser);
        return emprunts.stream()
                .map(EmpruntMapper::toResponse)
                .toList();
    }

    // Récupération de tous les emprunts
    // Modification des informations d'un emprunt
    // Suppression d'un emprunt par son ID

}
