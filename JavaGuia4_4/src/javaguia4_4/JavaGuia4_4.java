/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia4_4;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Juan Vanden
 */
public class JavaGuia4_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

    
        Scanner scanner = new Scanner(System.in);

        System.out.println("matriz 4x4 random.");
        //System.out.println("Defina n:");
        //int n = scanner.nextInt();
        //scanner.nextLine();

        int n = 4;
        
        int[][] array = new int[n][n];
        int[][] arrayTraspose = new int[n][n];
        
        fillArray(n, array);

        useArray(n, array, arrayTraspose);

        printArray(n, array, arrayTraspose);
    }

    public static void fillArray(int n, int[][] array) {
        
        Random random = new Random();
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                array[i][j] = random.nextInt(9);
            }
        }

    }
    
    
    
    public static void useArray(int n, int[][] array, int[][] arrayTraspose) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arrayTraspose[j][i] = array[i][j]; 
            }
        }

    }


    public static void printArray(int n, int[][] array, int[][] arrayTraspose) {

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < n; j++) {
                System.out.print(arrayTraspose[i][j]);
            }
            System.out.println("");
        }
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < n; j++) {
                System.out.print(array[i][j]);
            }
            System.out.println("");
        }
    }
}
