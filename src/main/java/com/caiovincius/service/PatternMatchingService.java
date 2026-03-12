package com.caiovincius.service;

import com.caiovincius.model.Usuario;
import org.springframework.stereotype.Service;

@Service
public class PatternMatchingService {

    public String demonstrarPatternMatching() {
        Usuario user = new Usuario("João", 30, "joao@email.com");
        return analisarDado(user);
    }

    private String analisarDado(Object obj) {
        return switch (obj) {
            case Usuario(String nome, int idade, String email) when idade > 18 ->
                "Usuário adulto: %s (%s)".formatted(nome, email);

            case Usuario(String nome, int idade, String email) when idade <= 18 ->
            "Usuário menor: %s".formatted(nome);

            case String s -> "Texto recebido: %s".formatted(s);
            case Integer i when i > 100 -> "Número grande: %d".formatted(i);
            case null -> "Objeto nulo recebido";
            default -> "Tipo desconhecido";
        };
    }
}