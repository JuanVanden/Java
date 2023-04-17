/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaguia3_2;

import java.util.Scanner;

/**
 *
 * @author Juan Vanden
 */
public class JavaGuia3_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner read = new Scanner(System.in); // Creamos el Scanner

        int n = 0;

        System.out.println("cuantas personas va a ingresar?");
        n = read.nextInt();

        read.nextLine();// Leer un num

        person(n, read);

        read.close();
    }

    public static void person(int n, Scanner read) {
    String option = "si"; // Declarar variable fuera del do-while y asignar valor inicial
    int count = 0; // Contador de personas ingresadas
    
       
        while (count < n && option.equalsIgnoreCase("si")) {
        String name;
        int age = 0;
        
        System.out.println("Ingrese el nombre de la persona");
        name = read.nextLine();
        System.out.println("Ingrese la edad");
        age = read.nextInt();

        System.out.println("Persona " + name);

        if (age >= 18) {
            System.out.println("Es mayor, tiene " + age + " años");
        } else {
            System.out.println("Es menor, tiene " + age + " años");
        }
        
        read.nextLine(); // Consumir el salto de línea
        
        count++; // Aumentar el contador de personas ingresadas
        
        if (count < n) {                
            // Leer la opción para continuar o no
            System.out.println("¿Desea ingresar otra persona? (si/no)");
            option = read.nextLine();

            // Verificar si la opción es válida
            while (!option.equalsIgnoreCase("si") && !option.equalsIgnoreCase("no")) {
                System.out.println("Opción inválida, ingrese si o no");
                option = read.nextLine();
            }       
        }     
    }
}
}

