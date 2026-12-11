package org.example;

import java.util.Arrays;

public class Ejercicio2_vectores {

    static void main(String[] args) {

        int numeritos[] = {2,1,4,5,6}; //[6,5,4,1,2]

        for (int i = 0; i < (numeritos.length/2); i++) {

            int aux = numeritos[numeritos.length-i-1]; //6
            numeritos[numeritos.length-i-1]=numeritos[i]; // 6 pisado por 2
            numeritos[i]=aux;

        }

        System.out.println(Arrays.toString(numeritos));

    }
}
