package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ooiiccvv {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] v = br.readLine().split(" ");
        int casos = Integer.parseInt(v[0]);

        for (int i = 0; i < casos; i++) {

            String[] valores = br.readLine().split(" ");
            String[] letras = {"O","I","C","V"};

            for (int j = 0; j < 4; j++) {

                if (Integer.parseInt(valores[j])!=0){
                    for (int k = 0; k < Integer.parseInt(valores[j]); k++) {

                        System.out.print(letras[j]);

                    }
                }

            }

            System.out.println();

        }
    }

}
