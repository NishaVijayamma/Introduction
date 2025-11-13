package Alternativ;

import java.util.Scanner;

/*
Läs in ett tal. Skriv ut om talet är mindre än 10, mindre än 100 eller större än 100.
 */
public class Assignment30 {
    public static void main(String[] args) {
        // Read the number
        Scanner scan =  new Scanner(System. in);
        System.out.println("Enter the  number");
        // save the number
        int num = scan.nextInt();
        // Check if the number is less 10,100 or greater than 100
        if (num < 10 )
        {
            System.out.println(" Number is less than 10");
        }
        else if (num < 100)
        {
            System.out.println(" Number is less than 100");
        }
        else
            System.out.println(" Number is greater than 100");
    }
}
