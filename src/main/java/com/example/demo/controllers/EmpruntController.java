package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.request.EmpruntRequest;
import com.example.demo.dto.response.EmpruntResponse;
import com.example.demo.services.EmpruntService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@Tag(name = "Emprunt", description = "API pour la gestion des emprunts")
@RequestMapping("/api/emprunts")
public class EmpruntController {

    @Autowired
    private EmpruntService empruntService;

    @PostMapping("/create")
    @PreAuthorize("hashRole('ADMIN')")
    @Operation(summary = "Créer un emprunt", description = "Permet de créer un nouvel emprunt pour un livre par un utilisateur")
    public ResponseEntity<EmpruntResponse> addEmprunt(@Valid @RequestBody EmpruntRequest empruntRequest){
        EmpruntResponse empruntResponse = empruntService.addEmprunt(empruntRequest);
        return ResponseEntity.ok(empruntResponse);
    }

    @GetMapping("/byUser")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Récupérer tous les emprunts d'un utilisateur", description = "Permet de récupérer tous les emprunts effectués par un utilisateur spécifique")
    public ResponseEntity<List<EmpruntResponse>> getAllEmpruntByUserId(@RequestParam int idUser) {
        List<EmpruntResponse> emprunts = empruntService.getAllEmpruntByUserId(idUser);
        return ResponseEntity.ok(emprunts);
    }
    
}
