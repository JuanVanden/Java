/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia2_5;

import java.util.Scanner;

/**
 *
 * @author Juan Vanden
 */
public class JavaGuia2_5 {
    
    public static void main(String[] args) {
 Scanner read = new Scanner(System.in); // Creamos el Scanner

 
        int numLimite = 0;   
        int numEntero = 0;
        int numSuma = 0;
        boolean result;
 
         System.out.println("Ingrese limite superior");
        numLimite = read.nextInt(); // Leer un entero
        
        
        do {
            
       System.out.println("Ingrese un numero");    
                    
        numEntero = read.nextInt(); // Leer un entero
                
        numSuma = numSuma + numEntero   ;
        
        } while (numSuma < numLimite) ;
         System.out.println("La suma de los números ingresados es mayor o igual al límite superior.");
        
    } 
        } 
    