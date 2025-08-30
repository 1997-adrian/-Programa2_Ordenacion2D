/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa2_ordenacion2d;

import java.util.Arrays;

/**
 *
 * @author User
 */


 import java.util.Arrays;

public class Programa2_Ordenacion2D {

    
    public static void ordenarFila(int[][] matriz, int fila) {
        if (fila < 0 || fila >= matriz.length) {
            System.out.println("Número de fila inválido.");
            return;
        }
        Arrays.sort(matriz[fila]);
    }

    
    public static void mostrarMatriz(int[][] matriz) {
        for (int[] f : matriz) {
            for (int e : f) System.out.print(e + "\t");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matriz = {
            {12, 5, 9},
            {7, 3, 11},
            {6, 15, 2}
        };

        System.out.println("Matriz original:");
        mostrarMatriz(matriz);

        int filaAOrdenar = 2; 
        ordenarFila(matriz, filaAOrdenar);

        System.out.println("\nMatriz con la fila " + filaAOrdenar + " ordenada:");
        mostrarMatriz(matriz);
    }
}
