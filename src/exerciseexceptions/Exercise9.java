package exerciseexceptions;

import java.util.InputMismatchException;
import java.util.Scanner;
/*
Skriv ett program som läser in heltal med Scanner-metoden nextInt().
Fånga InputMismatchException om användaren skriver något som inte är ett heltal.
 */

public class Exercise9 {
    public static void main(String[] args) {
        System.out.println(("Enter integer number"));
        Scanner scan = new Scanner(System.in);
        try{
            int numbers = scan.nextInt();
            System.out.println(" Number is "+ numbers);

        }catch (InputMismatchException ime){
            System.out.println("Enter an integer number, don't enter any text or decimal"+ime);
        }
        catch ( Exception e){
            System.out.println(" enter a valid integer"+e);
        }
    }
}
