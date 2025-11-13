package Repetition;
/*
Skapa ett program som läser in 100 tal och räknar och skriver ut hur många gånger talet 7 har
lästs in
 */

import java.util.Scanner;

public class Assignment51 {
    public static void main(String[] args) {
        // Read 10 numbers
        Scanner scan = new Scanner(System.in);
        System.out.println(" Enter 10 numbers");
        // To find  how many times 7 comes in the numbers, initialize a variable count
        int count =0;
        // Loop 10 times for the numbers
        for(int i =0;i <10;i++)
        {
            int numbers = scan.nextInt();
            // Whenever a 7 comes in the numbers then increment the count variable
             if (numbers ==7){
                 count++;
                 System.out.println("Seven is here");
             }


        }
        // Print how many times seven comes
        System.out.println("Number seven comes" +" " + count + "times");
    }
}
