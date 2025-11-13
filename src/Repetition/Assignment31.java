package Repetition;

/*
Skapa ett program som läser in ett antal tal och skriver ut dem. Talföljdens slut
markeras med 0.
 */

import java.util.Scanner; // import scanner class to get the user input
import java.util.ArrayList;  // import the ArrayList class


public class Assignment31 {
    public static void main(String[] args) {
        //Create a scanner object for entering the input numbers
        Scanner myObj = new Scanner(System.in);
        System.out.println("Enter the numbers:");
        // Read the number
        int number = myObj.nextInt();
        // Create array list to save the numbers
        ArrayList<Integer> myNumbers = new ArrayList<Integer>();
        // if the input is not equal to 0 then save the numbers in the array list
        while (number != 0){
            myNumbers.add(number);
            number = myObj.nextInt();
        } // if the number entered is 0 then exit the loop and print the number sequence
        for (Integer i : myNumbers) {
            System.out.print(i);
        }
        //System.out.println(myNumbers); // print all the numbers in an array

    }
}
