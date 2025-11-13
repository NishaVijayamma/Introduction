package Alternativ;

import java.util.Scanner;

/*
Skapa ett program där ett tal läses in och det skrivs ut om talet är positivt eller
negativt.
 */
public class Assignment25 {
    public static void main(String[] args) {
        // Read the number using Scanner class
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the number:");
        // number can be positive or negative
        double num = scan.nextDouble();

        // check the number is positive or negative
        //if the number is positive print the number is positive else negative
        if ( num>=0){
            System.out.println(" Number is positive");
        }
        else
            System.out.println(" Number is negative");
    }
}
