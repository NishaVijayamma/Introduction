package Repetition;
/*
Skapa ett program där indata består av 101 tal. Bestäm och skriv ut summan av de tal
som är större än första talet samt summan av de tal som är mindre än första talet.
 */

import java.util.Scanner;

public class Assignment55 {
    public static void main(String[] args) {
        // Scanner class to read 101 numbers
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the first  number");
        // Read first number
        int numberFirst = scan.nextInt();
        // Variables for sum
        int sumMax=0;
        int sumMin =0;
        // Loop 100 times
        for (int i=1; i<=100;i++){
            // Read 100 numbers
            System.out.println("Enter the numbers");
            // Read all the other 100 numbers
            int numbers = scan.nextInt();
            // Check if the numbers are greater than first number
            if (numbers > numberFirst){
                 // add the numbers > firstnumber
                sumMax= sumMax + numbers;
            }
            // Check if the numbers are less than first number
            else if (numbers< numberFirst) {
                // add the numbers < second number
                sumMin =sumMin+ numbers;

            }
            else {
                System.out.println(" Same number");
            }
        }
        // Print the sum of numbers > firstnumber and sum of numbers < first number
        System.out.println(" Sum of numbers greater than first number"+" " + sumMax);
        System.out.println(" Sum of numbers less than first number"+" " + sumMin);
    }
}
