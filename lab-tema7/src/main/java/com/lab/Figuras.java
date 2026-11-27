package com.lab;

public class Figuras {
    
    private static final double PI = 3.14;

    public static double calcularAreaCirculo(double radio) {
        return PI * radio * radio;
    }

    public static double calcularAreaRectangulo(double base, double altura){
        return base * altura;
    }

    public static double calcularAreaTriangulo(double base, double altura){
        return base * altura / 2;
    }

    private static void mostrarArea(String figura, double area) {
        System.out.println("Área del " + figura + ": " + area);
    }

    public static void main(String[] args) {
        mostrarArea("Circulo",calcularAreaCirculo(5));
        mostrarArea("Rectangulo", calcularAreaRectangulo(4, 6));
        mostrarArea("Triangulo", calcularAreaTriangulo(3,8));
    }
}
