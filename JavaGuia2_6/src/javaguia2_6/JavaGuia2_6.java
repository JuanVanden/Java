/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia2_6;

import java.util.Scanner;

/**
 *
 * @author Juan Vanden
 */
public class JavaGuia2_6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner read = new Scanner(System.in); // Creamos el Scanner

        int numUno = 0;
        int numDos = 0;
        int opcion = 0;

        do {
            System.out.println("Ingrese un num");
            numUno = read.nextInt(); // Leer un entero
        } while (numUno <= 0);

        do {
            System.out.println("Ingrese un num");
            numDos = read.nextInt(); // Leer un entero       
        } while (numDos <= 0);

        do {

            System.out.println("Ingrese una opcion:");
            System.out.println("1 sumar: ");
            System.out.println("2 restar: ");
            System.out.println("3 multiplicar: ");
            System.out.println("4 dividir: ");
            System.out.println("5 salir: ");

            opcion = read.nextInt(); // Leer un entero  
            
            switch (opcion) {

      
        
                case 1:
                    System.out.println("Resultado :" + (numUno + numDos));
                    break;
                case 2:
                    System.out.println("Resultado :" + (numUno - numDos));
                    break;
                case 3:
                    System.out.println("Resultado : " + (numUno * numDos));
                    break;
                case 4:
                    if (numDos == 0) {
                        System.out.println("No se puede dividir por cero");
                    } else {
                        System.out.println("Resultado : " + (numUno / numDos));
                    }
                    break;
                case 5:
                     System.out.println("Fin");
                    break;
                default:
                System.out.println("Opcion invalida");
                break;
            }
        } while (opcion != 5);

    }
}

