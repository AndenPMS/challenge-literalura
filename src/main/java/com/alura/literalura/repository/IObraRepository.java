package com.alura.literalura.repository;

import com.alura.literalura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IObraRepository extends JpaRepository<Libro, Integer> {
    List<Libro> findByIdioma(String idioma);
}