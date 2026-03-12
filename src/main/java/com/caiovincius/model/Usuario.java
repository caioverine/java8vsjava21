package com.caiovincius.model;

public record Usuario(String nome, int idade, String email) {
    public Usuario {
        if (idade < 0) {
            throw new IllegalArgumentException("Idade não pode ser negativa");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
    }
}