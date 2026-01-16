package com.brunopereira.library.service;

import com.brunopereira.library.model.Livro;
import com.brunopereira.library.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LivroService {

    @Autowired
    private LivroRepository repository;

    public void deletarLivro(Long id) {
        Livro livro = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado"));

        if (!livro.isDisponivel()) {
            throw new RuntimeException("Não é permitido excluir um livro que está emprestado!");
        }

        repository.deleteById(id);
    }
}