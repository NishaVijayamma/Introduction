package Repetition;
/*
Läs in ett antal tal. 9999 ska vara stoppvärde. Beräkna och skriv ut medelvärdet av de
inlästa talen. Tänk på vad som händer om det första inlästa talet är stoppvärdet
 */

import java.util.Scanner;

public class Assignment56 {
    public static void main(String[] args) {
        // Scanner class to read numbers
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the numbers");

        // When the number is 9999 then stop reading numbers and calculates the mean of the numbers



        int sum =0;
        int count =0;
        int numbers = scan.nextInt();
        // Read numbers
        while (numbers!=9999 ) {

            // find the sum to calculate mean
            sum = sum + numbers;
            // increment the count
            count++;
            // Read other numbers
            numbers = scan.nextInt();
        }

            if (count>0) {

                System.out.println(" Mean of the numbers are " + sum/count);

            }
            else{
                System.out.println(" stop the Program ");
            }








        //System.out.println("Stop the program ,the number is 9999");
    }
}
