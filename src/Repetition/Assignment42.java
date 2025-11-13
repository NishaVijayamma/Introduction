package Repetition;
/*
    Skapa ett program som läser in och adderar tjugo heltal. Summan ska skrivas ut.
 */

import java.util.Scanner;

public class Assignment42 {
    public static void main(String[] args) {
// Read the  whole numbers between 1 and 20
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the input numbers");

        // Add  the numbers 1 to 20 and print the sum
        int sum =0;
        for (int i =1; i<=20 ;i++){

            int numbers = scan.nextInt();
            sum =sum+numbers;
            System.out.println(sum);
        }
    }
}
