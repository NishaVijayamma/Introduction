package exerciseexceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Divisionupdated {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        boolean read = true;
        while (read) {

            try {
                int numerator = scan.nextInt();
                int denominator = scan.nextInt();

                int quotient = numerator / denominator;
                System.out.println("Answer is " + quotient);
                read = false;


            } catch (ArithmeticException e) {
                read =true;
                System.out.println(" Enter denominator number greater than zero");
                scan.nextLine();
            } catch (InputMismatchException e) {
                read =true;
                System.out.println(" Enter a valid positive number not enter a text or decimals ");
                scan.nextLine();
            } catch (Exception e) {
                read =true;
                System.out.println(" Enter a valid number");
                scan.nextLine();
            }
        }
    }
}
