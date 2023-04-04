/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia1_5;

import java.text.DecimalFormat;
import java.util.Scanner;

/**
 *
 * @author Juan Vanden
 */
public class JavaGuia1_5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
                // metodo scanner nombrado como "read"
        Scanner read = new Scanner (System.in);
                //creo objeto de redondeo    
        DecimalFormat df = new DecimalFormat("#.##");
        
                //inicializacion de variable
        int number, numDouble, numTriple;
        double  numSqrt;
                //usa metodo println
        System.out.println("Ingresa un numero entero");
                //usa el metodo read que definimos mas arribam con el metodo next
        number = read.nextInt();
                //operacion matematica
        numDouble =   number * 2 ;     
                //operacion matematica
        numTriple =   number * 3 ; 
                //operacion matematica
        numSqrt = Math.sqrt(number);
                //imprimir por consola
        System.out.println(number + ", " + numDouble + ", " + numTriple + ", " + df.format(numSqrt) );
    }
    
}
