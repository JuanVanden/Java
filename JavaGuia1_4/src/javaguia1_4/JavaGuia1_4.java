/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia1_4;

import java.util.Scanner;

/**
 *
 * @author Juan Vanden
 */
public class JavaGuia1_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
            // metodo scanner nombrado como "read"
        Scanner read = new Scanner (System.in);
                //inicializacion de variable
        int celsius, farenheit;
                //usa metodo println
        System.out.println("Ingresa cuantos grados centigrados hacen");
                //usa el metodo read que definimos mas arribam con el metodo next
        celsius = read.nextInt();
                //operacion matematica
        farenheit =   32 + ( 9 * celsius / 5 );            
                //imprimir por consola
        System.out.println(farenheit );
    }
    
}
