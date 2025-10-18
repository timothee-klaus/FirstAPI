package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.request.AuthRequest;
import com.example.demo.dto.request.UserRequest;
import com.example.demo.dto.response.JwtResponse;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.mappers.UserMapper;
import com.example.demo.models.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.jwt.JwtService;

@Service
public class UserService {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /*
     * public JwtResponse authenticate(AuthRequest authRequest) {
     * User user = userRepository.findByEmail(authRequest.email())
     * .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED,
     * "Email invalide"));
     * 
     * if (!passwordEncoder.matches(authRequest.password(), user.getPassword())) {
     * throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,
     * "Mot de passe incorrect");
     * }
     * 
     * String token = jwtService.generateToken(user);
     * 
     * //Réponse finale retourné à l'utilisateur
     * JwtResponse jwtResponse = new JwtResponse(token,
     * UserMapper.toResponse(user));
     * return jwtResponse;
     * }
     */

    public JwtResponse authenticate(AuthRequest authRequest) {
        System.out.println("=== DEBUT AUTHENTIFICATION ===");
        System.out.println("Email: " + authRequest.email());

        User user = userRepository.findByEmail(authRequest.email())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email invalide"));

        System.out.println("User trouvé: " + user.getEmail());
        System.out.println("Password encodé en BDD: " + user.getPassword().substring(0, 10) + "...");

        boolean matches = passwordEncoder.matches(authRequest.password(), user.getPassword());
        System.out.println("Password match: " + matches);

        if (!matches) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Mot de passe incorrect");
        }

        String token = jwtService.generateToken(user);
        System.out.println("Token généré: " + token.substring(0, 30) + "...");
        System.out.println("=== FIN AUTHENTIFICATION ===");

        return new JwtResponse(token, UserMapper.toResponse(user));
    }

    // Ajout d'un User
    public UserResponse register(UserRequest userRequest) {

        // Création de l'entité proprement dit
        User user = UserMapper.requestToModel(userRequest);

        // Encodage du mot de passe avant la sauvegarde
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Sauvegarde de l'entité en base de données
        userRepository.save(user);

        // Retour du DTO de réponse
        return UserMapper.toResponse(user);
    }

    // Récupération d'un User par son ID
    public UserResponse getUserById(int idUser) {
        User user = userRepository.findById(idUser)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Aucun User trouvé avec l'ID " + idUser));

        return UserMapper.toResponse(user);
    }

    // Récupération de toUser les Users
    public List<UserResponse> getAllUsers() {
        List<User> Users = userRepository.findAll();
        return Users.stream().map(
                User -> UserMapper.toResponse(User))
                .toList();
    }

    // Modification des informations d'un User
    public UserResponse updateBook(UserRequest userRequest) {
        User userMisAJour = userRepository.save(UserMapper.requestToModel(userRequest));
        return UserMapper.toResponse(userMisAJour);
    }

    // Suppression d'un User par son ID
    public void deleteBook(int idUser) {
        userRepository.deleteById(idUser);
    }

}
