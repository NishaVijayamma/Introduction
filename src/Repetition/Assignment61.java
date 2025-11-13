package Repetition;
/*
Skapa ett program som läser en följd av positiva tal sorterade i växande ordning.
Talföljdens slut anges med en nolla. Om det finns fel i sorteringsordningen ska utskrift ske
enligt följande exempel:
 1 1 2 7 4 6 12 16 13 8 12 24
 */

import java.util.Scanner;

public class Assignment61 {
    public static void main(String[] args) {
        // Read positive numbers using scanner class
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the positive numbers");
        int count = 0;
        int oldnumber = 0;
        int sortingError =0;
        //increment the value of count if a number is entered
        int number = scan.nextInt();
        // a number read so count is incremented
        count =1;
        // Loop ends when the number is 0
        while( number>0){
            // increment the counter when the numbers are entering

            number= scan.nextInt();
            count++;
            // check if the  number is less than previous number
            if (number<oldnumber){
                // if it is less  count to that number represents which place the sorting error occured
                sortingError = count;
                // Print the error place and value
                System.out.println("Number at"+" " + sortingError+ " is wrong and the value is " + number);
            }
            // current is now the previous one and repeats the loop until 0 is entered
            oldnumber =number;

        }


    }
}
