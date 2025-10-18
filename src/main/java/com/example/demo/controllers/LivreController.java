package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.request.LivreRequest;
import com.example.demo.dto.response.LivreResponse;
import com.example.demo.services.LivreService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/livres")
@Tag(name = "Livres", description = "API pour les opérations CRUD sur les livres")
public class LivreController {

    @Autowired
    private LivreService livreService;

    @GetMapping("/all")
    @Operation(summary = "Récupérer tous les livres", description = "Retourne une liste de tous les livres disponibles")
    @ApiResponse(responseCode = "200", description = "Liste des livres récupérée avec succès")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<LivreResponse>> getAllBooks() {
        List<LivreResponse> livres = livreService.getAllBooks();
        return ResponseEntity.ok(livres);
    }

    @GetMapping("/{idLivre}")
    @Operation(summary = "Récupérer un livre par son ID", description = "Retourne les détails d'un livre spécifique en fonction de son ID")
    @ApiResponse(responseCode = "200", description = "Livre récupéré avec succès")
    @ApiResponse(responseCode = "400", description = "ID du livre invalide")
    @ApiResponse(responseCode = "404", description = "Aucun livre n'a été trouve avec cet id")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<LivreResponse> getBookById(@PathVariable int idLivre) {
        LivreResponse response = livreService.getBookById(idLivre);
        return ResponseEntity.ok(response);
    }

    @PostMapping("create")
    @Operation(summary = "Créer un nouveau livre", description = "Ajoute un nouveau livre à la bibliothèque")
    @ApiResponse(responseCode = "200", description = "Livre créé avec succès")
    @ApiResponse(responseCode = "400", description = "Données de la requête invalides")
    @ApiResponse(responseCode = "409", description = "Un livre avec le même ISBN existe déjà")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<LivreResponse> createBook(@Valid @RequestBody LivreRequest livreRequest) {
        LivreResponse response = livreService.addBook(livreRequest);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update")
    @Operation(summary = "Mettre à jour un livre", description = "Modifie les informations d'un livre existant")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> updateBook(@Valid @RequestBody LivreRequest livreRequest){
        livreService.updateBook(livreRequest);
        return ResponseEntity.ok("Livre modifié avec succès");
    }

    @DeleteMapping("/delete/{idLivre}")
    @Operation(summary = "Supprimer un livre", description = "Supprime un livre de la bibliothèque en fonction de son ID")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteBook(@PathVariable int idLivre){
        livreService.deleteBook(idLivre);
        return ResponseEntity.ok("Livre supprimé avec succès");
    }
}
