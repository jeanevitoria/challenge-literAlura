package com.alura.challenge.api.dto;

import java.util.List;

public record DadosLivro(
    Long id,
    String title,
    List<String> subjects,
    List<DadosAutor> authors,
    List<String> summaries,
    List<String> translators, 
    List<String> bookshelves,
    List<String> languages,
    Boolean copyright,
    String mediaType,
    Object formats, 
    Integer downloadCount
) {}

