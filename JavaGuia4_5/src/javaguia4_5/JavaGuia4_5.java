/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia4_5;


import java.util.Random;

public class JavaGuia4_5 {

    public static void main(String[] args) {
        int n = 4;

        int[][] matriz = generarMatrizAntisimetrica(n);

        imprimirMatriz(matriz);
    }

    public static int[][] generarMatrizAntisimetrica(int n) {
        Random random = new Random();
        int[][] matriz = new int[n][n];

        // Generar valores aleatorios para la diagonal principal
        for (int i = 0; i < n; i++) {
            matriz[i][i] = random.nextInt(10);
        }

        // Generar valores aleatorios para la mitad inferior de la matriz
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                int valor = random.nextInt(10);
                matriz[i][j] = valor;
                matriz[j][i] = -valor;
            }
        }

        return matriz;
    }

    public static void imprimirMatriz(int[][] matriz) {
        int n = matriz.length;
        System.out.println("Matriz antisimétrica generada:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}