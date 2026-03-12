package com.caiovincius.model;

public final class Circulo extends Forma {
    private final double raio;

    public Circulo(double raio) {
        if (raio <= 0) throw new IllegalArgumentException("Raio deve ser positivo");
        this.raio = raio;
    }

    @Override
    double calcularArea() {
        return Math.PI * raio * raio;
    }

    @Override
    String descricao() {
        return "Círculo com raio %.2f".formatted(raio);
    }

    public double getRaio() {
        return raio;
    }
}