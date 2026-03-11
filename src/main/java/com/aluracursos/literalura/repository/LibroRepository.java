package com.aluracursos.literalura.repository;

import com.aluracursos.literalura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public class LibroRepository extends JpaRepository<Libtro, Long> {

    opcional<Libro> findByTituloContainsIgnoreCase(String titulo);
    List<Libro> findByIdiomas(String Idioma);
    List<Libro> findTop10ByOrderByNumeroDeDescargasDesc();

}
