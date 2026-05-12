package org.cuatrovientos.ed;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CadenaTest {

    private Cadena cadena;

    @BeforeEach
    void setUp() {
        cadena = new Cadena();
    }

    @Test
    void testLongitudNormal() {
        assertEquals(5, cadena.longitud("Hola!"));
    }

    @Test
    void testLongitudCadenaVacia() {
        assertEquals(0, cadena.longitud(""));
    }

    @Test
    void testVocalesNormal() {
    	assertEquals(4, cadena.vocales("murciélago"));
    }

    @Test
    void testVocalesCadenaVacia() {
        assertEquals(0, cadena.vocales(""));
    }

    @Test
    void testInvertirNormal() {
        assertEquals("aloh", cadena.invertir("hola"));
    }

    @Test
    void testInvertirCadenaVacia() {
        assertEquals("", cadena.invertir(""));
    }

    @Test
    void testContarLetraNormal() {
        assertEquals(3, cadena.contarLetra("banana", 'a'));
    }

    @Test
    void testContarLetraCadenaVacia() {
        assertEquals(0, cadena.contarLetra("", 'a'));
    }
}
