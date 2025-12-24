package com.literAluraChallengeJava.literAluraChallengeJava.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LibroDTO {
    
    @JsonAlias("id")
    private Long id;
    
    @JsonAlias("title")
    private String titulo;
    
    @JsonAlias("authors")
    private List<AutorDTO> autores;
    
    @JsonAlias("languages")
    private List<String> idiomas;
    
    @JsonAlias("download_count")
    private Integer numeroDescargas;
    
    // Constructor vacío
    public LibroDTO() {
    }
    
    // Getters y Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public List<AutorDTO> getAutores() {
        return autores;
    }
    
    public void setAutores(List<AutorDTO> autores) {
        this.autores = autores;
    }
    
    public List<String> getIdiomas() {
        return idiomas;
    }
    
    public void setIdiomas(List<String> idiomas) {
        this.idiomas = idiomas;
    }
    
    public Integer getNumeroDescargas() {
        return numeroDescargas;
    }
    
    public void setNumeroDescargas(Integer numeroDescargas) {
        this.numeroDescargas = numeroDescargas;
    }
}

