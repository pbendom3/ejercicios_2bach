package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class Vectores {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero[] = new int[6];

        numero[5]=10;
        numero[0]=10;

        System.out.println(Arrays.toString(numero));

        int numeros[] = {23,45,33,11,45,67};
        System.out.println(Arrays.toString(numeros));

        String nombres[] = new String[4];

        for (int i = 0; i < nombres.length; i++) {

            System.out.println("introduce nombre del alumno " + (i+1) +": ");
            String nombre = teclado.next();
            nombres[i]=nombre;

        }

        System.out.println(Arrays.toString(nombres));

        teclado.nextLine();

        String entrada = teclado.nextLine();


    }


}
