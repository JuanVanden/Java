package javaguia4_2;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class JavaGuia4_2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Vamos a ingresar n números aleatorios y mostrarlos por pantalla");
        System.out.println("Defina n:");
        int n = scanner.nextInt();
        scanner.nextLine();

        int[] vector = new int[n];
        fillVector(n, vector);

        int[] numSpotter = new int[n];
        useVector(n, vector, numSpotter, scanner);

        printVector(n, numSpotter);
        scanner.nextLine();
    }

    public static void fillVector(int n, int[] vector) {

        Random random = new Random();

        for (int i = 0; i < n; i++) {
            vector[i] = random.nextInt(101); // Genera un número aleatorio entre 0 y 100
        }
    }

    public static void useVector(int n, int[] vector, int[] numSpotter, Scanner scanner) {

        System.out.println("¿Qué número quiere encontrar?");
        int num = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            int temp = vector[i];
            if (temp == num) {
                numSpotter[i] = i;
            }
        }
    }

    public static void printVector(int n, int[] numSpotter) {

        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (numSpotter[i] != 0) {
                found = true;
                System.out.println(i + ": " + numSpotter[i]); 
            }
        }

        if (!found) {
            System.out.println("El número no se encontró en el vector.");
        }
    }
}

