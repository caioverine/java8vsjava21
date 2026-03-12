package com.caiovincius.model;

public sealed abstract class Forma permits Circulo, Retangulo {
    abstract double calcularArea();
    abstract String descricao();
}