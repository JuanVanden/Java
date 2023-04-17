package javaguia4_6;

import java.util.Random;
import java.util.Scanner;

public class JavaGuia4_6 {

    public static void main(String[] args) {
        
        boolean isMagic = true;
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("matriz 3x3 magic.");
        int n = 3;

        int[][] array = new int[n][n];
        int[][] arrayTraspose = new int[n][n];

        fillArray(n, array, scanner);

        useArray(n, array, isMagic);

        printArray(n, array);
        
        System.out.print(isMagic); // retorna isMagic;
        
    }

    public static void fillArray(int n, int[][] array, Scanner scanner) {

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Ingrese un valor para la posición [" + i + "][" + j + "]: ");
                array[i][j] = scanner.nextInt();
            }
        }
    }

    public static boolean useArray(int n, int[][] array, boolean isMagic) {
    int sumaDiagonal = 0;
    int sumaHorizontal = 0;
    int sumaVertical = 0;

    // Sumar diagonal
    for (int i = 0; i < n; i++) {
        sumaDiagonal += array[i][i];
    }

    // Sumar horizontal y vertical
    for (int i = 0; i < n; i++) {
        sumaHorizontal = 0;
        sumaVertical = 0;
        for (int j = 0; j < n; j++) {
            sumaHorizontal += array[i][j];
            sumaVertical += array[j][i];
        }
        if (sumaHorizontal != sumaDiagonal || sumaVertical != sumaDiagonal) {
            isMagic = false;
            return isMagic;
        }
    }

    return isMagic;
}

    public static void printArray(int n, int[][] array) {
        System.out.println("La matriz es: ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println("");
        }
    }
}
