package Repetition;
/*
Skapa ett program som låter användaren bestämma hur många tal han vill läsa in. Det största
och minsta värdet av talen ska beräknas och skrivas ut.
 */


import java.util.Scanner;

public class Assignment59 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the total count of number");
        // read the total number of number
        int count = scan.nextInt();
        int minimum =0;
        int maximum =0;

        //int number;
        // Print the minimum and maximum value
        //Loop until count is reached

        // enter the number
        int number =scan.nextInt();
        // set the first number as max and min
        maximum = number;
        minimum = number;
        // Loop until count is reached
            for (int i =0; i <count-1;i++){
                // enter 10 number
                number =scan.nextInt();
                // Check if the number are greater than the maximum value read above
                if (number > maximum) {
                    maximum = number;
                }
                //Check if the number are less than the minimum number set above.
                if(number< minimum){
                    minimum= number;
                }
            }
            // Print minimum and maximum value
        System.out.println("Maximum number is " + maximum);
        System.out.println("Minimum number is" + minimum);




    }
}
