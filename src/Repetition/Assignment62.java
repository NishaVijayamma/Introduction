package Repetition;
/*
Skapa ett program som läser in 10 heltal. Kontrollera att talen ligger i området 5000 till
10000. Om alla talen är inom intervallet ska “RÄTT“ skrivas ut.
OBS! 10 tal ska läsas in, även om något tal är utanför det tillåtna intervallet
 */

import java.util.Scanner;

public class Assignment62 {
    public static void main(String[] args) {
        // Read 10 integers using scanner class
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter 10 numbers");
        String result = " ";
        // Loop 10 times
        for (int i=0; i <10;i++){
            int numbers = scan.nextInt();

            if (numbers>=5000 && numbers<=10000){
                result = "RÄTT";
            }
            else {
               result =" Number is  not in the range";
            }
        }
        System.out.println( result);
    }
}
