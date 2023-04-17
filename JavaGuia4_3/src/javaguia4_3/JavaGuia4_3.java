package javaguia4_3;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class JavaGuia4_3 {

    public static void main(String[] args) {

        
        int[] digitCount = new int[6]; // digitCount[0] se usará para los números con 0 dígitos
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Vamos a ingresar n números aleatorios y contar cuántos tienen 1, 2, 3, 4 o 5 dígitos.");
        System.out.println("Defina n:");
        int n = scanner.nextInt();
        scanner.nextLine();

        int[] vector = new int[n];
        fillVector(n, vector);

        useVector(n, vector, digitCount);

        printVector(n, digitCount);
    }

    public static void fillVector(int n, int[] vector) {

        Random random = new Random();

        for (int i = 0; i < n; i++) {
            vector[i] = random.nextInt(10001); // Genera un número aleatorio entre 0 y 10000
        }
    }

    public static void useVector(int n, int[] vector, int[] digitCount) {

        for (int i = 0; i < n; i++) {
            int temp = vector[i];
            int cantDigitos = (int) (Math.log10(temp) + 1);
            if (cantDigitos == 1) {
                digitCount[1]++;
            } else if (cantDigitos == 2) {
                digitCount[2]++;
            } else if (cantDigitos == 3) {
                digitCount[3]++;
            } else if (cantDigitos == 4) {
                digitCount[4]++;
            } else if (cantDigitos == 5) {
                digitCount[5]++;
            }
        }
    }

    public static void printVector(int n, int[] digitCount) {

        for (int i = 1; i <= 5; i++) {
            System.out.println("Números con " + i + " dígito(s): " + digitCount[i]);
        }
    }
}
