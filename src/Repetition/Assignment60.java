package Repetition;

import java.util.Scanner;

/*
Skapa ett program där indata består av en följd av positiva heltal. Avbryt inläsningen
med 0. Beräkna antalet gånger två intilliggande tal är lika.
 */
public class Assignment60 {
    public static void main(String[] args) {
        // Enter the positive integers using scanner class

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the positive numbers");
        // To calculate how many times the numbers are same, initialize a variable count
        int count =0;

        // Read positive numbers
        int number= scan.nextInt();
        int oldNum = 0;
        // Stop reading the numbers when 0 is entered
        while(number>0){
            number= scan.nextInt();
            // check if the two numbers are same
            if (number == oldNum){

                //increment the count if they are same
                count++;
            }
            // current number is the previous number
            oldNum= number;

        }
        // Print if the numbers are equal
        System.out.println("Total number of adjacent numbers are equal  "  +count);

    }

}
