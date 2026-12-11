package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Vectores_2 {

    static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String nombres = br.readLine();

        String[] nombress = nombres.split(",");

        System.out.println(Arrays.toString(nombress));


    }
}
