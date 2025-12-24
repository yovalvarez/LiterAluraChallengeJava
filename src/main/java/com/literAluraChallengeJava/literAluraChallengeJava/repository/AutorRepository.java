package com.literAluraChallengeJava.literAluraChallengeJava.repository;

import com.literAluraChallengeJava.literAluraChallengeJava.modelo.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
    
    // Buscar autor por nombre
    Optional<Autor> findByNombre(String nombre);
    
    // Buscar autores vivos en un determinado año
    @Query("SELECT a FROM Autor a WHERE a.anioNacimiento <= :anio AND (a.anioFallecimiento >= :anio OR a.anioFallecimiento IS NULL)")
    List<Autor> findAutoresVivosEnAnio(@Param("anio") Integer anio);
}

