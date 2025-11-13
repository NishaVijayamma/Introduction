package Alternativ;
/*
Skapa ett program som testar om ett tal är 0-9 men inte 5. Skriv ut lämplig text.
 */

import java.util.Scanner;

public class Assignment22 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the input number");
        // Read the number
        int number = scan.nextInt();

        // Check if the number is in between 0 and 9 but not 5
        if (number>=0 && number <=9 && number !=5){
            System.out.println("Number is in between 0 and 9");

        }

    }
}
