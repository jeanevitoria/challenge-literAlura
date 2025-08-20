package com.alura.challenge.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.alura.challenge.api.entities.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    
}
