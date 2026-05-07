package com.br.edu.unipam.demo.repository;

import com.br.edu.unipam.demo.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {

}
