/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package EggIntroJava;

import java.util.Scanner;

/**
 *
 * @author Juan Vanden
 */
public class HolaMundo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // metodo scanner nombrado como "read"
        Scanner read = new Scanner (System.in);
        //inicializacion de variable
        String name;
        //usa metodo println
        System.out.println("Ingresa tu nombre");
        //usa el metodo read que definimos mas arribam con el metodo next
        name = read.next();
        //imprimir por consola
        System.out.println("hola mundo, soy " + name + ", chau");
    }
    
}
