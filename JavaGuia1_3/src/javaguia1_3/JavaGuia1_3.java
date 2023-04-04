/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia1_3;

import java.util.Scanner;

/**
 *
 * @author Juan Vanden
 */
public class JavaGuia1_3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
            // metodo scanner nombrado como "read"
        Scanner read = new Scanner (System.in);
                //inicializacion de variable
        String frase;
                //usa metodo println
        System.out.println("Ingresa una frase");
                //usa el metodo read que definimos mas arribam con el metodo next
        frase = read.nextLine();
                
                //imprimir por consola
        System.out.println(frase.toUpperCase() + "," + frase.toLowerCase() );
    }
    
}
