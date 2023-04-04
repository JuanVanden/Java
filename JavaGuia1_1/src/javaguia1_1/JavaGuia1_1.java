/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia1_1;

import static com.sun.org.apache.xalan.internal.xsltc.compiler.util.Type.Int;
import java.util.Scanner;

/**
 *
 * @author Juan Vanden
 */
public class JavaGuia1_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
               // metodo scanner nombrado como "read"
        Scanner read = new Scanner (System.in);
                //inicializacion de variable
        int number1, number2;
                //usa metodo println
        System.out.println("Ingresa un numero");
                //usa el metodo read que definimos mas arribam con el metodo next
        number1 = read.nextInt();
                //usa metodo println
        System.out.println("Ingresa otro numero");
                //usa el metodo read que definimos mas arribam con el metodo next
        number2 = read.nextInt();
                //imprimir por consola
        System.out.println(number1 + " + " + number2 + " = " + (number1 + number2));
                
    }
    
}
