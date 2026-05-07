package com.br.edu.unipam.demo.repository;

import com.br.edu.unipam.demo.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
