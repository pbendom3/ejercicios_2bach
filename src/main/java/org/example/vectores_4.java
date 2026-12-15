package org.example;

import java.util.Arrays;

public class vectores_4 {
    static void main() {

        int numeritos []={1,2,3,4,5,20,29,98,10025,36,35};
        int numeritoos []=new int[numeritos.length -1];

        int posicion_borrar = 8;
int contador=0;
        for (int i = 0; i < numeritos.length; i++) {
            if (i!=posicion_borrar){
                numeritoos[contador]=numeritos[i];
                contador=contador+1;
            }
        }
        System.out.println(Arrays.toString(numeritoos));
    }
}
