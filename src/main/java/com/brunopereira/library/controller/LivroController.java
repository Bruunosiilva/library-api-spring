package com.brunopereira.library.controller;

import com.brunopereira.library.model.Livro;
import com.brunopereira.library.repository.LivroRepository;
import com.brunopereira.library.service.LivroService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livros")
public class LivroController {

    @Autowired
    private LivroRepository repository;

    @Autowired
    private LivroService service;

    @Operation(summary = "Lista todos os livros do acervo")
    @GetMapping
    public List<Livro> listarTodos() {
        return repository.findAll();
    }

    @Operation(summary = "Cadastra um novo livro")
    @PostMapping
    public Livro criar(@RequestBody Livro livro) {
        return repository.save(livro);
    }

    @Operation(summary = "Exclui um livro respeitando as regras de negócio")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletarLivro(id);
        return ResponseEntity.noContent().build();
    }
}