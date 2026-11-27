package com.lab;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrimoTest {
    @Test
    void dosEsPrimo() {
        assertTrue(Primo.esPrimo(2));
    }

    @Test
    void sieteEsPrimo() {
        assertTrue(Primo.esPrimo(7));
    }

    @Test
    void diecisieteEsPrimo(){
        assertTrue(Primo.esPrimo(17));
    }

    @Test
    void nueveNoEsPrimo() {
        assertFalse(Primo.esPrimo(9));
    }

    @Test
    void unoNoEsPrimo() {
        assertFalse(Primo.esPrimo(1));
    }

    @Test
    void ceroNoEsPrimo() {
        assertFalse(Primo.esPrimo(0));
    }

    @Test
    void numeroNegativoNoEsPrimo() {
        assertFalse(Primo.esPrimo(-7));
    }
}
