package Alternativ;
/*
Skapa ett program som läser in kroppstemperaturen och skriver ut ett lämpligt meddelande
om temperaturen är mindre än 35 grader eller större än 42 grader.
*/

import java.util.Scanner;

public class Assignment24 {
    public static void main(String[] args) {
        // Read the body temperature using scanner class
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the body temperature in degree:");
        double bodyTemp = scan.nextDouble();
        //  check the body temperature less than 35 or greater than 42
        if (bodyTemp < 35){
            System.out.println(" Body temperature is less than 35 degree  " + bodyTemp);
        }
        else if( bodyTemp > 42){
            System.out.println(" Body temperature is greater than 42 degree " + bodyTemp);
        }
        else {
            System.out.println("Error");
        }

    }
}
