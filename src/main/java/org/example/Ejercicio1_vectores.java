package org.example;

public class Ejercicio1_vectores {

    public static void main(String[] args) {

        int numeritos[] = {3,4,5,2,1,5,4,32};

        int suma = 0;

        for (int i = 0; i < numeritos.length; i++) {
            //suma = suma + numeritos[i];
            suma += numeritos[i];
        }

        System.out.println("El resultado es " + suma);

    }

}
