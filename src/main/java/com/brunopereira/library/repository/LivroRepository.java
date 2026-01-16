package com.brunopereira.library.repository;

import com.brunopereira.library.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
    // Métodos como save(), findAll() e deleteById() já estão inclusos!
}