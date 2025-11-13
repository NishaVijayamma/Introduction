package Alternativ;
/*
Skapa ett program som läser in tre tal och avgör vilket tal som är minst. Resultatet ska
skrivas ut.
 */

import java.util.Scanner;

public class Assignment27 {
    public static void main(String[] args) {
        // Read three numbers using scanner class
        // Read first number
        Scanner scan1 =  new Scanner(System. in);
        System.out.println(" Enter the first number");
        int num1= scan1.nextInt();// save the first number in num1
        // Read second number
        //Scanner scan2 =  new Scanner(System. in);
        System.out.println(" Enter the second number");
        int num2= scan1.nextInt();// save the second number in num2
        // Read third number
        //Scanner scan3 =  new Scanner(System. in);
        System.out.println(" Enter the second number");
        int num3= scan1.nextInt();// save the third number in num3

        // Compare three numbers to find which number is the minimum among three numbers.

        if (num1 > num2 ) { // check num1 is greater than num2 ; if so then check num2 with num 3
            if ( num2 > num3) // if num 2 is greater than num3 then print num3 is the minimum number
            {
                System.out.println(num3 + " ,Number3 is the minimum number");
            }
            else { // if num 2 is less  than num3 then print num2 as minimum
                System.out.println( num2 + " Number2 is the minimum number ");
            }
        }
        else if(num2 > num1){ //check num12 is greater than num1 ; if so then check num1 with num 3
            if ( num1 > num3 ) {// if num 1 is greater than num3 then print num3 is the minimum number
                System.out.println(num3 + " ,Number3 is the minimum number");
            }
            else{ // if num 1 is less  than num3 then print num1 as minimum
                System.out.println(num1 + " ,Number1 is the minimum number");
            }
        }

        else{ // if all numbers are equal print them equal
            System.out.println("Numbers are equal");
        }
    }
}
