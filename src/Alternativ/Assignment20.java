package Alternativ;
/*
Skapa ett program som läser in ett tal. Om talet är mellan 0 och 9 ska kvadraten på talet
skrivas ut. Annars ska lämpligt felmeddelande ges.
 */

import java.util.Scanner;

public class Assignment20 {
    public static void main(String[] args) {
        //Read a number
        Scanner scan = new Scanner(System.in); //  scanner class object
        System.out.println("Enter the number :");

        int number = scan.nextInt();

        // if number is between 0 and 9 then print the square of the number else print an error message

        if (number >= 0 & number<= 9 ){
            System.out.println(( number*number));
        }
        else{ System.out.println(" Error");}

    }
}
