package Alternativ;
/*
Skapa ett program som testar om ett tal är mindre än -10 eller större än +10. I så fall ska ett
lämpligt meddelande ges.
 */

import java.util.Scanner;

public class Assignment21 {
    public static void main(String[] args) {
        //Read a number
        Scanner scan = new Scanner(System.in); //  scanner class
        System.out.println("Enter the number :");
        // Save the number
        int number = scan.nextInt();

        //  check if the number is less than -10 or greater than +10
        if ( number < -10 || number > +10 ){

            System.out.println(" Error! Number is not within range");

        }
        else
            // if the number is between -10 and +10 then print correct
            System.out.println(" Correct number");
    }
}
