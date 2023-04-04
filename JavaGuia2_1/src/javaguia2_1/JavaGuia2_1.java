/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia2_1;

import java.util.Scanner;

/**
 *
 * @author Juan Vanden
 */
public class JavaGuia2_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
   Scanner leer = new Scanner(System.in); // Creamos el Scanner
        
       
        System.out.println("Ingrese un numero entero");

        int numReal;
        boolean result;
        
        int numEntero = leer.nextInt(); // Leer un entero
                
        numReal = numEntero % 2 ;
        
        if (numReal == 0) {
            result = true;
            System.out.println("es par? " + result); // Se imprime el real
        } else {
            result = false;
            System.out.println("es par? " + result); // Se imprime el real
        };
        




    }
    
}
