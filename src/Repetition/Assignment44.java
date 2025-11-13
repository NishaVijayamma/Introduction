package Repetition;

import java.util.Scanner;

/*
Skapa ett program som låter användaren bestämma hur många tal han vill summera. Läs in
detta antal tal och summera dem Skriv ut summan.
 */
public class Assignment44 {
    public static void main(String[] args) {
        // Enter  total number of numbers to sum
        Scanner scan = new Scanner(System.in);
        System.out.println(" Enter total number of numbers");
        // save the totalnumber
        int count = scan.nextInt();
        int sum =0;
        // Loop until the count
        for (int i =0; i<=count; i++){
            // Enter the numbers
            int numbers = scan.nextInt();
            // sum of the numbers entered
            sum= sum+numbers;

        }
        //print the sum
        System.out.println(" Sum of the numbers:"+ sum);


    }
}
