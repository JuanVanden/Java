/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia3_8;

import java.util.Scanner;

public class JavaGuia3_8 {
    public static void main(String args[]) {
        
        int sides = 0;
        int i = 0;
        int j = 0;
  
        System.out.println("cantidad de lados: ");
        Scanner read = new Scanner(System.in);
        sides = read.nextInt();
  
        //primer linea
        for (i=0; i<sides; i++) {
            
            for (j=0; j<sides; j++) {
                
                if ((i==0 || i==sides-1
                    || j==0 || j==sides-1))
                                        {
                        System.out.print("*");
                                        }
                else {System.out.print(" ");}
            }
            
                 System.out.println();
        
 
        
   
        
        }
    }
}