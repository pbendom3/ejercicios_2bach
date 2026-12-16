package org.example;

import java.util.Arrays;

public class Ejercicio_9 {
    static void main() {

        String frase = "Hola, que tal, estoy en clase tecleando mucho";
        frase=frase.replace(",","");
        String palabras [] = frase.split(" ");
        System.out.println(Arrays.toString(palabras));

String palabra_best = "";
        for (int i = 0; i < palabras.length; i++) {
            if (palabra_best.length()< palabras[i].length()){
                palabra_best = palabras[i];
            }
        }
        System.out.println(palabra_best);

        int numeritos [] = {10,5,9,6,3};
        int comodin = numeritos[0];
        for (int i = 0; i < numeritos.length ; i++) {

            if (comodin > numeritos[i]) {
                comodin = numeritos[i];
            }
        }
        System.out.println(comodin);
    }






}
