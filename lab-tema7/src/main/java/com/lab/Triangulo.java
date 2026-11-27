package com.lab;

public class Triangulo implements Figura{
    private final double base;
    private final double altura;
    
    public Triangulo(double base, double altura){
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea(){
        return base * altura / 2;
    }
    
    @Override
    public String obtenerNombre(){
        return "Triangulo";
    }
}
