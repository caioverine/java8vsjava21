package com.caiovincius.model;

public sealed class Retangulo extends Forma permits Quadrado {
    protected final double altura;
    protected final double largura;

    public Retangulo(double altura, double largura) {
        if (altura <= 0 || largura <= 0) 
            throw new IllegalArgumentException("Dimensões devem ser positivas");
        this.altura = altura;
        this.largura = largura;
    }

    @Override
    double calcularArea() {
        return altura * largura;
    }

    @Override
    String descricao() {
        return "Retângulo %.1fx%.1f".formatted(largura, altura);
    }
}