package com.lab;
import java.util.List;

public class ReporteAreas {

    public void imprimir(List<Figura> figuras) {
        for(Figura figura : figuras) {
            System.out.println("Area del " +  figura.obtenerNombre() + ": " + figura.calcularArea());
        }
    }
}
