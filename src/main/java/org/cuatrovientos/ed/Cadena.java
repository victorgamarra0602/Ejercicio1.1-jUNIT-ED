package org.cuatrovientos.ed;

public class Cadena {

    public int longitud(String cadena) {
        return cadena.length();
    }

    public int vocales(String cadena) {
        int count = 0;
        for (char c : cadena.toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) {
                count++;
            }
        }
        return count;
    }

    public String invertir(String cadena) {
        return new StringBuilder(cadena).reverse().toString();
    }

    public int contarLetra(String cadena, char caracter) {
        int count = 0;
        for (char c : cadena.toCharArray()) {
            if (c == caracter) {
                count++;
            }
        }
        return count;
    }
}
