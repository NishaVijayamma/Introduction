package Repetition;
/*
Skapa ett program som läser in en följd av positiva tal som ska vara sorterade i växande
ordning. Talföljdens slut anges med en nolla. Om det finns fel i sorterings-ordningen ska
meddelandet “Fel sorteringsordning“ skrivas ut.
 */
/*
Create a program that reads in a sequence of positive numbers that should be sorted in ascending
order. The end of the sequence is indicated by a zero. If there is an error in the sort order, the message
“Incorrect sort order” should be printed.
 */

import java.util.Scanner;

public class Assignment63 {
    public static void main(String[] args) {
        // Read positive numbers using scanner class
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the positive sorted numbers");
       // initialize the previous number as 0
        int oldnumber = 0;

        int numbers = scan.nextInt();

        // Loop ends when the number is 0
        while( numbers >0) {
            // check the number with the previous number
            if (numbers > oldnumber) {
               // if the current number > previous one then the previous number is replaced by current one
                oldnumber = numbers;
            }
            else
            {
                // If the previous number is greater then print incorrect
                System.out.println(" Incorrect sort order");
            }
            // enter the nxt number
            numbers = scan.nextInt();
        }


    }
}
