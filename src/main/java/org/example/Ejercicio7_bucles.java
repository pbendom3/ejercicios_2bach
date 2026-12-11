package org.example;

public class Ejercicio7_bucles {

    static void main() {

        //hola soy una cadena
        // anedac anu yos aloh
        String frase = "hola soy una cadena";

        int tam = frase.length()-1;

        for (int i = tam; i >=0; i--) {
            System.out.print(frase.charAt(i));
        }

    }
}
