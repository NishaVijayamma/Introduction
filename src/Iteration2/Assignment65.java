package Iteration2;

import java.util.Scanner;

/*
Indata består av 100 positiva tal. Skapa ett program för beräkning av skillnaden mellan det
största talet och det näst största talet.
 */
public class Assignment65 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the 10 positive numbers");

        int count=0;
        // initialize largest number and second largest number as 0
        int big =0;
        int nextBig =0;

        while( count<10){
            //Read numbers
            int  number = scan.nextInt();
            //  if the number > largest
            if (number> big) {
                // largest number is assigned to second largest
                nextBig=big;
                // number is assigned to largest number
                big = number;
            }

            //increment count
            count++;


        }
        int difference = big - nextBig;
        System.out.println(" Scond largest number is =" + nextBig+"Largest numbert is ="+ big );
        System.out.println(" Difference between largest and second largest is ="+ difference);

    }
}
