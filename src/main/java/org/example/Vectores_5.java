package org.example;

import java.util.Arrays;

public class Vectores_5 {
    static void main() {

        int numeritos[]={1,5,2,3,9};
        int numeritos_rotados[]=new int[numeritos.length];

        for (int i = 0; i < numeritos.length; i++) {

            if ((numeritos.length -1)==i){
               numeritos_rotados[0]=numeritos[i];
            }else{
                    numeritos_rotados [i+1] = numeritos [i];
                }
        }
        System.out.println(Arrays.toString(numeritos_rotados));
    }







}
