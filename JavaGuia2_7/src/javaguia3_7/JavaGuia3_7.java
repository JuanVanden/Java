package javaguia3_7;

import java.util.Scanner;

public class JavaGuia3_7 {
    public static void main(String args[]) {
        String text;
        int countGood = 0;
        int countBad = 0;
        

        do {
            System.out.println("Ingrese un string:");
            Scanner read = new Scanner(System.in);
            text = read.nextLine();

            if (text.length() < 5 || !text.substring(0, 1).equals("X") || !text.substring(4, 5).equals("O")) 
            {
                countBad = countBad + 1;
                continue;
            } 
                else {countGood = countGood + 1;
                continue;
                        
            }

        } while (!text.equals("&&&&&"));

        System.out.println("Good: " + countGood + " Bad: " + (countBad -1) );
    }
}