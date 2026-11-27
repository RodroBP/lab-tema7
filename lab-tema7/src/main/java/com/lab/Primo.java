package com.lab;

public class Primo {
    
    public static boolean esPrimo(int numero){
        if (numero <= 1) {
            return false;
        }

        for (int i = 2; i * i <= numero; i ++) {
            if (numero % i == 0) {
                return false;
            }
        }

        return true;
    }
}
