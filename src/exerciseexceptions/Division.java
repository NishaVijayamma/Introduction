package exerciseexceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Division {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);

        try{
            int numerator = scan.nextInt();
            int denominator = scan.nextInt();

                int quotient = numerator / denominator;

                System.out.println("Answer is " + quotient);

        }catch(ArithmeticException ae){
            System.out.println(" Enter denominator number greater than zero"+ae);
        }catch(InputMismatchException ime){
            System.out.println(" Enter a valid positive number not enter a text or decimals " + ime);
        } catch(Exception e){
            System.out.println(" Enter a valid number"+e);
        }
    }
}
