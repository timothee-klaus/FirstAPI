package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.Livre;

public interface LivreRepository extends JpaRepository<Livre, Integer> {

}
