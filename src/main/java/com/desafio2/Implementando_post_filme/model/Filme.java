package com.desafio2.Implementando_post_filme.model;

// Classe que representa um Filme
public class Filme {
    private String titulo;
    private Integer ano;
    private String genero;

    // Construtor vazio (necessário para o Spring)
    public Filme(){}

    // Construtor completo
    public Filme(String titulo, Integer ano, String genero) {
        this.titulo = titulo;
        this.ano = ano;
        this.genero = genero;
    }

    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}
