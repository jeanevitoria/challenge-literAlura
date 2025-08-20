package com.alura.challenge.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.alura.challenge.api.entities.Autor;

public interface AutorRepository extends JpaRepository<Autor, Long> {
}
