package com.lab;

public class Primo {
    
    public static boolean esPrimo(int numero){
        if (numero <= 1) {
            return false;
        }
        if (numero == 2) {
            return true;
        }
        if (numero % 2 == 0) {
            return false;
        }


        return !tieneDivisor(numero);
    }

    private static boolean tieneDivisor(int numero) {
        // Si un número tiene un divisor mayor que su raíz, también tiene uno menor,
        // así que basta con revisar hasta ahí.
        for (int divisor = 3; divisor <= numero / divisor; divisor += 2) {
            if (numero % divisor == 0) {
                return true;
            }
        }
        return false;
    }
}