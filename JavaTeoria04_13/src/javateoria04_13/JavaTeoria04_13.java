/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javateoria04_13;

import java.util.Scanner;


/**
 *
 * @author Juan Vanden
 */
public class JavaTeoria04_13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("ingrese cantidad de integrantes del equipo");
        int n = scanner.nextInt();
        scanner.nextLine(); // consume extra newline character
        
        String[] vector = new String[n];
        
        fillVector(n, vector, scanner);
       
        printVector(n, vector); 
        scanner.nextLine(); // consume remaining newline character
        
    }
    
    public static void fillVector(int n, String[] vector, Scanner scanner) {
        
        for (int i = 0; i < n; i++) {
            
            System.out.println("ingrese el integrante n " + (i+1));
            //scanner.nextLine(); // consume extra newline character
            vector[i] = scanner.nextLine();
            
            
        }
            
        
    }
    
    public static void printVector(int n, String[] vector) {
        
        for (int i = 0; i < n; i++) {
            
            
            System.out.println("integrante n " + (i+1) + ": " + vector[i]);
              
        }
      
    }
  
}
