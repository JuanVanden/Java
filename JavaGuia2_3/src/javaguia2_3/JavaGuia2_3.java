/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia2_3;

import java.util.Scanner;

/**
 *
 * @author Juan Vanden
 */
public class JavaGuia2_3 {

    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
   Scanner read = new Scanner(System.in); // Creamos el Scanner
        
   String text;    
   
   do {
   
        System.out.println("Ingrese una frase de 8 letras");
        text = read.next();
   
        
        if (text.length() == 8) {
            System.out.println("correcto"); // Se imprime el real
        } else {
            System.out.println("vuelva a intentar"); // Se imprime el real
        };
        
   }    while (text.length() != 8);
        
   

    }
    
}
