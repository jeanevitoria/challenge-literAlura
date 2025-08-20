package com.alura.challenge.api.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.alura.challenge.api.dto.DadosAutor;
import com.alura.challenge.api.dto.DadosLivro;
import com.alura.challenge.api.entities.Autor;
import com.alura.challenge.api.entities.Livro;
import com.alura.challenge.api.repository.AutorRepository;
import com.alura.challenge.api.repository.LivroRepository;
import com.alura.challenge.api.services.APIService;

import jakarta.transaction.Transactional;

@RestController
public class LivroController {
    @Autowired
    private APIService api;

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private LivroRepository repositorio;

    @Transactional
    public void cadastrarLivro(DadosLivro dados) {
        Livro livro = new Livro(dados);

        List<Autor> autoresGerenciados = new ArrayList<>();

        for (Autor autor : livro.getAuthors()) {
            if (autor.getId() != null) {
                // Autor já existe, pegamos a referência gerenciada
                autoresGerenciados.add(autorRepository.getReferenceById(autor.getId()));
            } else {
                // Autor novo, salvamos primeiro
                Autor autorSalvo = autorRepository.save(autor);
                autoresGerenciados.add(autorSalvo);
            }
        }

        livro.setAuthors(autoresGerenciados);

        repositorio.save(livro); // Agora Hibernate consegue persistir
    }

    public List<Livro> getLivrosDB() {
        return repositorio.findAll();
    }

    public void obterLivro(DadosLivro dados) {
        System.out.println(dados);
    }

    public List<DadosLivro> buscarLivrosPorTitulo(String value) throws IOException, InterruptedException {
        List<DadosLivro> livros = api.queryLivros("https://gutendex.com/books?search=" + value);
        cadastrarLivro(livros.get(0));
        return livros;
    }

    public List<DadosLivro> buscarLivrosPorIdioma(String value) throws IOException, InterruptedException {
        List<DadosLivro> livros = api.queryLivros("https://gutendex.com/books?languages=" + value);
        cadastrarLivro(livros.get(0));
        return livros;
    }
}
