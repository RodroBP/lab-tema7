package com.lab;

import java.util.List;

public class MainFiguras {
    public static void main(String[] args) {
        List<Figura> figuras = List.of(
            new Circulo(5),
            new Rectangulo(4, 6),
            new Triangulo(3, 8),
            new Trapecio(6, 2, 4)
        );
        new ReporteAreas().imprimir(figuras);
    }
}
