/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javateoria03_11;

/**
 *
 * @author Juan Vanden
 */

   import java.util.Scanner;   

public class JavaTeoria03_11 {



    public static void main(String args[]) {
    
    
    String punto = "";    
    String text = "";
    
    do {
    
 
        
    System.out.println("ingrese una palabra finalizada en punto ");
    
    Scanner read = new Scanner(System.in);  
    text = read.nextLine();
    punto = text.length() > 0 ? text.substring(text.length() - 1) : "";
    

    } while (!punto.equals(".")) ;

        if (!text.equals(".")) {
            String endText = textConverted(text);
            System.out.println(endText);
        }
    }



    public static String textConverted(String text) {
    
    String newText = "";
    String finalText = "";
    int i = 0;
    
    for (i=0;i<text.length();i++) {
    
        switch (text.substring(i, i)) {
            case "a":
                newText = "@";
                break;
            case "e":
                newText = "#";
                break;
            case "i":
                newText = "$";
                break;
            case "o":
                newText = "%";
                break;
            case "u":
                newText = "*";
                break;
            default:
                newText = text.substring(i, i + 1);
                break;
  
          
        }        

            finalText = finalText.concat(newText);
    }
                
    return finalText;    
    
    }
    
}