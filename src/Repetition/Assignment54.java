package Repetition;
/*
Skapa ett program som läser in 100 heltal. Skriv ut hur många tal som är positiva och hur
många som är negativa av de inlästa talen
 */

import java.util.Scanner;

public class Assignment54 {
    public static void main(String[] args) {
        //Read 100  numbers
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the numbers");

        // Print the total number of positive and negative numbers from 100 numbers

        int countPositive=0;
        int countNegative =0;
        //Loop for 100 numbers
        for(int i =1; i<=100; i++) {
            // Read  numbers
            int numbers = scan.nextInt();
            // If the numbers are positive then increment the count for positive
            if (numbers > 0) {
                countPositive++;
            } else // if the numbers are negative increment the count for negative
            {
                countNegative++;
            }
        }
        // Print total number of positive and negative numbers
        System.out.println(" Total number of positive numbers are"+ " "+ countPositive);
        System.out.println(" Total number of negative numbers are"+ " "+ countNegative);
    }

}
