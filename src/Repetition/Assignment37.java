package Repetition;

import java.util.Scanner;

/*
Skapa ett program som läser in hur många tal användaren vill ange. Algoritmen ska sedan
läsa in detta antal tal och skriva ut dem.
 */
public class Assignment37 {
    public static void main(String[] args) {
        // Read how many numbers
        Scanner scan = new Scanner(System.in);
        System.out.println(" Enter how many numbers :");
        //Read how many times we want to loop
        int numberCount =scan.nextInt();
        //Read numbers
        int numbers;
       for (int i =0;  i<numberCount;i++){
           //Read numbers
              numbers= scan.nextInt();
           System.out.println(" Numbers are" + numbers );
        }


    }



}
