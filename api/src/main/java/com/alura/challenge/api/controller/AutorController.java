package com.alura.challenge.api.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.alura.challenge.api.dto.DadosAutor;
import com.alura.challenge.api.dto.DadosLivro;
import com.alura.challenge.api.entities.Autor;
import com.alura.challenge.api.repository.AutorRepository;
import com.alura.challenge.api.services.APIService;

@RestController
public class AutorController {
    @Autowired
    private APIService api;
    
    @Autowired
    private AutorRepository repositorio;

    public void cadastrarAutor(Autor autor) {
        repositorio.save(autor);
    }

    public Autor obterAutorDoDB(DadosAutor dados) {
        return repositorio.getReferenceById(dados.id());
    }

    public Autor buscarAutoresVivosPorAno(String value) throws IOException, InterruptedException {
        List<DadosAutor> dadosAutor = api.queryAutor("https://gutendex.com/books?author_year_start=" + value + "&author_year_end=" + value);
        Autor autor = new Autor(dadosAutor.get(0));
        return autor;
    }

    public Autor consultarAtoresDeLivro(String value) throws IOException, InterruptedException {
        List<DadosLivro> livros = api.queryLivros("https://gutendex.com/books?search=" + value);
        Autor autor = new Autor(livros.get(0).authors().get(0));
        return autor;
    }

}
