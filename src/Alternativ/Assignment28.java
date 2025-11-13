package Alternativ;
/*
Skapa ett program som läser in en temperatur. Om temperaturen är mellan 18 och
25 grader ska meddelandet “Lagom temp“ skrivas ut. Om det är varmare än 25grader ska
“För varmt“ skrivas ut och om det är kallare än 18grader ska “För kallt“ skrivas ut.
 */

import java.util.Scanner;

public class Assignment28 {
    public static void main(String[] args) {
        // Read the temperature using scanner class
        Scanner temp = new Scanner(System.in);
        System.out.println("Enter the temperature:");
        // Save the temperature
        double tempInDegrees = temp.nextDouble();
        // Check the temperature is between 18 and 25 then print  it is the moderate temperature.

        //if temp is above 25 then print it as Too hot.
            if (tempInDegrees> 25){
                System.out.println("Too Hot");
            }
            // if temp is below 18 then print it as  Too cold.
            else if (tempInDegrees< 18){
                System.out.println("Too Cold");
            }
            else{// Check the temperature is between 18 and 25 then print  it is the moderate temperature.
                System.out.println(" Moderate Temperature");
            }
    }
}
