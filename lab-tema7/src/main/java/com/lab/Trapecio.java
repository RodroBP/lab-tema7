package com.lab;

public class Trapecio implements Figura{
    private final double baseMayor;
    private final double baseMenor;
    private final double altura;

    public Trapecio(double baseMayor, double baseMenor, double altura){
        this.baseMayor = baseMayor;
        this.baseMenor = baseMenor;
        this.altura = altura;
    }

    @Override
    public double calcularArea(){
        return ((baseMayor + baseMenor) * altura) / 2;
    }
    
    @Override
    public String obtenerNombre(){
        return "Trapecio";
    }
}
