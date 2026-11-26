package com;

public class Figuras {
    
    public static double calc(String t, double a, double b) { 
    // Tiene nombres que no se entienden: 
    // t = figura geométrica,
    // a = en caso de círculo sirve como radio o como base en las demás,
    // b = sirve como altura.
        double r = 0;
        if (t.equals("circulo")) {
            r = 3.14 * a * a;
            System.out.println("Area del circulo: " + r);
        } else if (t.equals("rectangulo")) {
            r = a * b;
            System.out.println("Area del rectangulo: " + r);
        } else if (t.equals("triangulo")) {
            r = a * b / 2;
            System.out.println("Area del triangulo: " + r);
        } else {
            System.out.println("Figura no valida");
        }
        return r;
    }

    public static void main(String[] args) {
        calc("circulo", 5, 0);
        calc("rectangulo", 4, 6);
        calc("triangulo", 3, 8);
        calc("cuadrado", 2, 2);
    }
}
