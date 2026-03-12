package com.caiovincius.model;

public final class Quadrado extends Retangulo {
    public Quadrado(double lado) {
        super(lado, lado);
    }

    @Override
    String descricao() {
        return "Quadrado com lado %.1f".formatted(altura);
    }
}