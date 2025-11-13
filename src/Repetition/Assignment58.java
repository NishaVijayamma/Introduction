package Repetition;
/*
Skapa ett program som läser in 10 tal, bestämmer och skriver ut det största av talen.
 */

import java.util.Scanner;

public class Assignment58 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the  numbers");

        int count=1;
        int largest =0;

      while( count<=10){
            //Read numbers
          int  number = scan.nextInt();
            //  if the number > largest
            if (number> largest) {
                largest= number;
            }
            //increment count
          count++;
        }
        System.out.println( "Largest numbert is"+ largest);

    }
}
