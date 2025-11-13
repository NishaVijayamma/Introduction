package exerciseexceptions;

import java.util.InputMismatchException;
import java.util.Scanner;
/*
Läs in fem heltal och lägg dem i en array.
Se till att inläsningen pågår tills det att användaren har fyllt i fem heltal.
Användaren ska få ett tydligt felmeddelande om den skriver fel.

 */
public class Exercise11 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] numbers = new int[5];
        int count =0;
        while (count<5) {
            try {
                    System.out.print("Enter the numbers");
                    numbers[count] = scan.nextInt();
                    count++;
            } catch (InputMismatchException ime) {
                System.out.println(" Enter an integer number not a decimal or text"+ime);
                scan.next();

            }
            catch (Exception e) {
                System.out.println("Enter a valid integer"+e);
            }
        }
        for(int i =0;i<count;i++){
            System.out.println("Integer numbers are"+numbers[i]);
        }
    }
}
