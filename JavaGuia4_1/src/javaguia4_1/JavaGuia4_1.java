/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia4_1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;
/**
 *
 * @author Juan Vanden
 */
public class JavaGuia4_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("vamos a ingresar 100 numeros enteros y mostrarlos por pantalla desc");
        //int n = scanner.nextInt();
        //scanner.nextLine(); // consume extra newline character
        
        int n = 100;
        
        int[] vector = new int[n];
        
        fillVector(n, vector, scanner);
        
        orderVector(n, vector);
       
        printVector(n, vector); 
        scanner.nextLine(); // consume remaining newline character
        
    }
    
    public static void fillVector(int n, int[] vector, Scanner scanner) {
        
        for (int i = 0; i < n ; i++) {
            
           // System.out.println("ingrese el integrante n " + (i+1));
            //scanner.nextLine(); // consume extra newline character
            //vector[i] = scanner.nextLine();
            
            vector[i] = i+1;
            
        }
            
        
    }
    
    public static void orderVector(int n, int[] vector) {
        
        
         for (int i = 0; i < n / 2; i++) {
            int temp = vector[i];
            vector[i] = vector[n - i - 1];
            vector[n - i - 1] = temp;
         }
        
    }
            
    
    
    
    public static void printVector(int n, int[] vector) {
        
        for (int i = 0; i < n; i++) {
            
            
            System.out.println((i+1) + ": " + vector[i]);
              
        }
      
    }
  
    
}
