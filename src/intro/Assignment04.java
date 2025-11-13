package intro;

import java.util.Scanner;

/*
Skapa ett program som läser in tre tal och beräknar och skriver ut summan samt medelvärdet
av de tre talen.
 */
public class Assignment04 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
         // First number
            int number1 = scan.nextInt();

        // Second number
            int number2 =scan.nextInt();

       // Third number
             int number3 =scan.nextInt();
       // Sum of three numbers
        int sum = number1+ number2+number3;
        System.out.println( "Sum of three numbers is :" + sum);  // sum of three numbers
        //Average of three numbers
        float avg = (float)sum/3;
        System.out.println( "Avg of three numbers is :" + avg); // Print avg of three numbers
    }

}
