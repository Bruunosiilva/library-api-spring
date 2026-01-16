package com.brunopereira.library.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "tb_livros")
@Data // Gera Getters, Setters e toString automaticamente via Lombok
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título é obrigatório")
    @Column(nullable = false)
    private String titulo;

    @NotBlank(message = "O autor é obrigatório")
    private String autor;

    private String isbn;

    @Column(columnDefinition = "TEXT")
    private String resumoIA; // Campo para o resumo gerado por IA que você aprendeu

    private boolean disponivel = true;
}