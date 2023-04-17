
package javaguia3_4;

/**
 *
 * @author Juan Vanden
 */

import java.util.Scanner;

public class JavaGuia3_4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un número:");
        int num = scanner.nextInt();

        boolean result = isPrime(num);
        System.out.println("Es primo: " + result);
    }

    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }
}
