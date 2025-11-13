package exerciseexceptions;
/*
2.2. Uppdatera ditt program så att det fångar exceptions vid olika tillfällen
 (inläsning av tal respektive utskrift av namn)
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class Namesupdated {
    public static void main(String[] args) {
        String[] names ={"Ada", "Beda", "Cålle"};
        Scanner scan= new Scanner(System.in);
        int number = 0;
        try{

            System.out.println("Enter a number");
             number = scan.nextInt();


        } catch (InputMismatchException e)
        {
            System.out.println("Enter  any valid integer and don't write text or decimal number");
        }
        try{

            System.out.println("Name is " + names[number]);
        }catch (ArrayIndexOutOfBoundsException aiobe){
            System.out.println("Enter any  number 0, 1 or 2  and don't enter a number below or above this"+aiobe);
        }
        catch (Exception e) {
            System.out.println("Enter  any valid integer" );
        }
    }
}
