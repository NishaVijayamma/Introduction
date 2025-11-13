package Repetition;
/*
Skapa ett program som läser in 100 tal och beräknar och skriver ut summan av de positiva
talen.
 */

import java.util.Scanner;

public class Assignment52 {
    public static void main(String[] args) {
        // Read 100 numbers
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the 100 numbers");
        //Calculate and print the sum of positive numbers
        int sum =0;
        // Loop 100 times for  numbers
        for(int i = 1;i <=100;i++){
            // Read numbers
            int numbers= scan.nextInt();
            // Sum the numbers if they are positive
            if ( numbers >0 ){
                sum=sum+numbers;
            }
           // Print sum
            System.out.println("Sum of positive numbers"+" "+ sum);
        }

    }
}
