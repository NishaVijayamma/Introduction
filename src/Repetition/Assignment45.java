package Repetition;
/*
Skapa ett program där det undersöks hur många termer som behövs för att summan ska
bli större än 100 000. Termen ska läsas in.
 */

import java.util.Scanner;

public class Assignment45 {
    public static void main(String[] args) {
        // Enter the number
        Scanner scan =new Scanner(System.in);
        System.out.println("Enter the number");
        // Save the number
        int number =scan.nextInt();
        // Input number count to get the sum is greater than or equal to 100000
        int numCount =0;
        int sum=0;
        while (sum<=100000){
            // sum of the numbers
            sum = sum +number;
            // increment the count
            numCount++;

        }
        System.out.println(" Number of terms or count to get the sum >=100000" + "  "+ numCount);
    }
}
