package Repetition;
/*
Skapa ett program som läser in ett pris exkl moms och skriver ut priset inkl 25 % moms.
Inläsningen ska pågå tills 0 anges.
 */

import java.util.Scanner;

public class Assignment39 {
    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);
        System.out.println("Enter the price without moms");

        // read the price without moms
        int price = scan.nextInt();

       //Read the price until 0 is entered
        while(price != 0 )
       {
           // read the price with moms
           System.out.println("Price with moms" + price*1.25);
           price = scan.nextInt();
       }
        System.out.println("Finished program");





    }
}
