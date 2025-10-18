package com.example.demo.mappers;

import com.example.demo.dto.request.UserRequest;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.models.User;

public class UserMapper {
    public static UserResponse toResponse(User lecteur) {
        return new UserResponse(
                lecteur.getId(),
                lecteur.getNom(),
                lecteur.getEmail(),
                lecteur.getTelephone(),
                lecteur.getRole()
        );
    }

    public static User responseToModel(UserResponse userResponse) {
        User user = new User();
        user.setNom(userResponse.nom());
        user.setEmail(userResponse.email());
        user.setTelephone(userResponse.telephone());
        user.setRole(userResponse.role());
        return user;
    }
    public static User requestToModel(UserRequest userRequest) {
        User user = new User();
        user.setNom(userRequest.nom());
        user.setEmail(userRequest.email());
        user.setPassword(userRequest.password());
        user.setTelephone(userRequest.telephone());
        user.setRole(userRequest.role());
        return user;
    }
}
