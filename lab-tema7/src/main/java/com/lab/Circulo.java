package com.lab;

public class Circulo implements Figura {
    private static final double PI = 3.14;
    private final double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return PI * radio * radio;
    }

    @Override
    public String obtenerNombre() {
        return "Circulo";
    }
}
