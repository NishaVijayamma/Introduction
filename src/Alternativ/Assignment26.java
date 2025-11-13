package Alternativ;
/*
Skapa ett program som läser in två tal och skriver ut det största talet följt av orden “är störst
“. Om talen är lika ska “Talen är lika“ skrivas ut
 */

import java.util.Scanner;

public class Assignment26 {
    public static void main(String[] args) {
        // Read two numbers using scanner class
        // Read first number
        Scanner scan =  new Scanner(System. in);
        System.out.println(" Enter the first number");
        int num1= scan.nextInt();// save the first number in num1
        // Read second number
      //  Scanner scan2 =  new Scanner(System. in);
        System.out.println(" Enter the second number");
        int num2= scan.nextInt();// save the second number in num2

        // Compare the two number to find which number is greater  or the numbers are equal

            if (num1 >num2 )
            {
                System.out.println(num1 +" ,Number1 is the largest number");
            }
            else if(num2>num1){
                System.out.println(num2 +" ,Number2 is the largest number");
            }
            else{
                System.out.println("Numbers are equal");
            }
    }
}
