package com.alura.challenge.api.entities;

import java.util.ArrayList;
import java.util.List;

import com.alura.challenge.api.dto.DadosAutor;
import com.alura.challenge.api.dto.DadosLivro;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.ManyToMany;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "livros")
@Entity(name = "Livro")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ElementCollection
    private List<String> subjects = new ArrayList<>();

    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    private List<Autor> authors = new ArrayList<>();

    @ElementCollection
    private List<String> summaries = new ArrayList<>();

    @ElementCollection
    private List<String> languages = new ArrayList<>();

    private Integer downloadCount;

    public Livro(DadosLivro dados) {
        this.title = dados.title();
        this.subjects = dados.subjects();
        this.summaries = dados.summaries();
        this.languages = dados.languages();
        this.downloadCount = dados.downloadCount();
        if (dados.authors() != null) {
            this.authors = new ArrayList<>();
            for (DadosAutor autorDto : dados.authors()) {
                this.authors.add(new Autor(autorDto));
            }
        }
    }
}