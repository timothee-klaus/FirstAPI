package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.request.AuthRequest;
import com.example.demo.dto.request.UserRequest;
import com.example.demo.dto.response.JwtResponse;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.security.jwt.JwtService;
import com.example.demo.services.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User", description = "API pour la gestion des utilisateurs")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/login")
    @Operation(summary = "Authentifier un utilisateur", description = "Permet à un utilisateur de se connecter et de recevoir un token JWT")
    @ApiResponse(responseCode = "200", description = "Authentification réussie")
    @ApiResponse(responseCode = "401", description = "Tentative d'authentification échouée")
    @ApiResponse(responseCode = "400", description = "Données de la requête invalides")
    @ApiResponse(responseCode = "500", description = "Erreur serveur lors de l'authentification")
    public ResponseEntity<JwtResponse> login(@RequestBody AuthRequest request) {
        JwtResponse jwtResponse = userService.authenticate(request);

        //Extraction des infos nécessaire pour la réponse
        String token = jwtResponse.token();
        UserResponse user = jwtResponse.user();

        return ResponseEntity.ok(new JwtResponse(token, user));
    }

    @PostMapping("/register")
    @Operation(summary = "Enregistrer un nouvel utilisateur", description = "Permet de créer un nouveau compte utilisateur")
    @ApiResponse(responseCode = "200", description = "Utilisateur enregistré avec succès")
    @ApiResponse(responseCode = "400", description = "Données de la requête invalides")
    @ApiResponse(responseCode = "409", description = "Un utilisateur avec le même email existe déjà")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody UserRequest userRequest) {
        UserResponse userResponse = userService.register(userRequest);
        return ResponseEntity.ok(userResponse);
    }

    
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Récupérer tous les lecteurs", description = "Retourne une liste de tous les lecteurs enregistrés")
    @ApiResponse(responseCode = "200", description = "Liste des lecteurs récupérée avec succès")
    @ApiResponse(responseCode = "401", description = "Authentification requise - Accès refusé")
    @ApiResponse(responseCode = "403", description = "Accès refusé - privilèges insuffisants")
    @ApiResponse(responseCode = "500", description = "Erreur serveur lors de la récupération des lecteurs")
    public ResponseEntity<List<UserResponse>> getAllLecteurs() {
        List<UserResponse> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/authMe")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Récupérer les informations de l'utilisateur authentifié", description = "Retourne les détails de l'utilisateur actuellement authentifié")
    public ResponseEntity<UserResponse> authMe() {
        UserResponse userResponse = jwtService.getAuthenticatedUser();
        return ResponseEntity.ok(userResponse);
    }

    @DeleteMapping("/delete/{idUser}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Supprimer un lecteur", description = "Supprime un lecteur spécifique en fonction de son ID")
    public ResponseEntity<Void> deleteUser(@PathVariable int idUser) {
        userService.deleteBook(idUser);
        return ResponseEntity.noContent().build();
    }
}
