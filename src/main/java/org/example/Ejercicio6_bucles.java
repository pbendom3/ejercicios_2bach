package org.example;

import java.util.Scanner;

public class Ejercicio6_bucles {

    static void main() {

        Scanner teclado = new Scanner(System.in);

        int n = 4;
        int suma = 0;

        for (int i = 1; i <= n; i++) {
            System.out.println("Introduce nº"+i+": ");
            int num = teclado.nextInt();
            //suma = suma + num;
            suma += num;
        }

        System.out.println("Suma total: " + suma);

    }
}
