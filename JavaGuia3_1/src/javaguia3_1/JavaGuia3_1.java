/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia3_1;

/**
 *
 * @author Juan Vanden
 */

   import java.util.Scanner;   

public class JavaGuia3_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
   Scanner read = new Scanner(System.in); // Creamos el Scanner

        double numUno = 0;
        double numDos = 0;

        int opcion = 0;

   
            System.out.println("Ingrese un num");
            numUno = read.nextInt(); // Leer un num


    
            System.out.println("Ingrese otro num");
            numDos = read.nextInt(); // Leer un num       


        do {

                    double finalResult = 0;
            System.out.println("Ingrese una opcion:");
            System.out.println("1 sumar: ");
            System.out.println("2 restar: ");
            System.out.println("3 multiplicar: ");
            System.out.println("4 dividir: ");
            System.out.println("5 salir: ");

            opcion = read.nextInt(); // Leer un entero  
            
            switch (opcion) {

      
        
                case 1:
                    System.out.println("Resultado :" + (finalResult = sum(numUno, numDos)));
                    break;
                case 2:
                    System.out.println("Resultado :" + (finalResult = subs(numUno, numDos)));
                    break;
                case 3:
                    System.out.println("Resultado : " + (finalResult = mul(numUno, numDos)));
                    break;
                case 4:
                    if (numDos == 0) {
                        System.out.println("No se puede dividir por cero");
                    } else {
                        System.out.println("Resultado : " + (finalResult = div(numUno, numDos)));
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
    
    
      public static double sum(double num1, double num2) {
      double result = 0;
      
      result = num1 + num2;
      
      return result;
      }
    
      public static double subs(double num1, double num2) {
      double result = 0;
      
      result = num1 - num2;
      
      return result;
      }
      
      public static double mul(double num1, double num2) {
      double result = 0;
      
      result = num1 * num2;
      
      return result;
      }
    
      
      public static double div(double num1, double num2) {
      double result = 0;
      
      result = num1 / num2;
      
      return result;
      }
    
}

