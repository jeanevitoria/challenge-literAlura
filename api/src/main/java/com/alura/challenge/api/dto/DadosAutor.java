package com.alura.challenge.api.dto;

public record DadosAutor(
        Long id,
        String name,
        Integer birthYear,
        Integer deathYear) {
}
