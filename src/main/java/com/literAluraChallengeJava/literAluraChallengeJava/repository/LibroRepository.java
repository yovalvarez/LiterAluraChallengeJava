package com.literAluraChallengeJava.literAluraChallengeJava.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.literAluraChallengeJava.literAluraChallengeJava.modelo.Libro;

import java.util.List;
import java.util.Optional;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    
    // Buscar libro por titulo
    Optional<Libro> findByTitulo(String titulo);
    
    // Buscar libros por idioma
    List<Libro> findByIdioma(String idioma);
}

