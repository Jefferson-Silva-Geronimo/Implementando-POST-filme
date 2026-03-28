package com.desafio2.Implementando_post_filme.controller;

import com.desafio2.Implementando_post_filme.model.Filme;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// Define que é um controller REST
@RestController
// Caminho base dos endpoints
@RequestMapping("/filmes")
public class FilmeController {

    // Lista em memória para armazenar os filmes
    private List<Filme> listaFilmes = new ArrayList<>();

    // Endpoint POST para adicionar um filme
    @PostMapping
    public ResponseEntity<?> adicionarFilme(@RequestBody Filme novoFilme){
        // Validação 1: título obrigatório
        if(novoFilme.getTitulo() == null || novoFilme.getTitulo().isBlank()){
            return ResponseEntity.badRequest().body(Map.of("erro", "Título é obrigatório."));
        }
        // Validação 2: ano válido (entre 1888 e 2025)
        if(novoFilme.getAno() == null || novoFilme.getAno() < 1888 || novoFilme.getAno() > 2025){
            return ResponseEntity.status(422).body(Map.of("eroo", "Ano deve estar entre 1888 e 2025."));
        }

        // Validação 3: filme duplicado (mesmo título)
        boolean duplicado = listaFilmes.stream().anyMatch(f -> f.getTitulo().equalsIgnoreCase(novoFilme.getTitulo()));
        if(duplicado){
            return ResponseEntity.status(409).body(Map.of("erro", "Filme já existe na lista."));
        }

        // Adiciona na lista
        listaFilmes.add(novoFilme);
        // Retorna 201 Created com mensagem + filme
        return ResponseEntity.status(201).body(Map.of(
                "mensagem", "Filme adicionado com sucesso.",
                "filme", novoFilme
        ));
    }
}
