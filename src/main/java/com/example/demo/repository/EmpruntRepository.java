package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.Emprunt;

public interface EmpruntRepository extends JpaRepository<Emprunt, Integer>{

    List<Emprunt> findAllByLecteur_Id(int idUser);
    
}
