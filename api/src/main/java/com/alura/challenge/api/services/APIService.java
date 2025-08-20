package com.alura.challenge.api.services;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import org.springframework.stereotype.Service;

import com.alura.challenge.api.dto.APIResponse;
import com.alura.challenge.api.dto.DadosAutor;
import com.alura.challenge.api.dto.DadosLivro;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

@Service
public class APIService {

    private final HttpClient client = HttpClient.newBuilder()
        .followRedirects(HttpClient.Redirect.ALWAYS)
        .build();
    private final ObjectMapper objectMapper;

    public APIService() {
        objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    public String getRaw(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "Java HttpClient")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(">> [getRaw] Status code: " + response.statusCode());

        if (response.statusCode() != 200) {
            System.err.println("!! [getRaw] Erro na requisição. Código: " + response.statusCode());
            return "";
        }
        return response.body();
    }

    public List<DadosAutor> queryAutor(String url) throws IOException, InterruptedException {
        String json = getRaw(url);
        APIResponse<DadosAutor> response = objectMapper.readValue(json,
                new TypeReference<APIResponse<DadosAutor>>() {
                });
        List<DadosAutor> autores = response.results();

        return autores;
    }

    public List<DadosLivro> queryLivros(String url) throws IOException, InterruptedException {

        String json = getRaw(url);
        APIResponse<DadosLivro> response = objectMapper.readValue(json,
                new TypeReference<APIResponse<DadosLivro>>() {
                });
        System.out.println(response);
        List<DadosLivro> livros = response.results();

        return livros;
    }
}