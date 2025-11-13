package Repetition;
/*
Skapa ett program som läser in 10 korrekta tal. Korrekta tal är tal som ligger i området 5000
< n < 10000. Skriv ut summan samt medelvärdet för de korrekta talen
 */

import java.util.Scanner;

public class Assignment53 {
    public static void main(String[] args) {
        //Read 10 numbers in the range 5000<n<10000
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the numbers");

        // Print the sum and mean for the correct 10 numbers in the range
        int sum=0;
        int mean;
        int count=0;
        //Loop for 10 numbers
        for(int i =1; i<=10; i++){
            // Read 'n' numbers
            int n = scan.nextInt();
            // Correct number n in the range 5000 <n<10000
            if ( n> 5000 && n<10000 ){

                // increment the count when it is a correct number
                count++;
                // if the numbers are in the above range then add the correct numbers
                sum =sum+n;

            }

        }
        // Mean for the correct numbers
        mean =sum/count;
        // Print sum and mean
        System.out.println( "Sum  for correct numbers are: " +" " + sum) ;
        System.out.println("Mean  for correct numbers are: " +" " + mean );

    }
}
