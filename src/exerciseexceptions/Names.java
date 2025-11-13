package exerciseexceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

/*
Följande array finns i ditt program: String[] names = {"Ada", "Beda", "Cålle"};
1. Läs in ett tal som beskriver vilket namn man skall skriva ut i ordningen.
 Fånga eventuella exceptions


 */
public class Names {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        try{
          String[] names ={"Ada", "Beda", "Cålle"};
           int number = scan.nextInt();
            System.out.println(names[number]);
        }catch(ArrayIndexOutOfBoundsException aiobe){
            System.out.println("Enter any  number 0, 1 or 2  and don't enter a number below or above this"+aiobe);
        }catch (InputMismatchException e){
            System.out.println("Enter any  number 0, 1 or 2 and don't write in decimal or text");

        } catch (Exception e) {
            System.out.println("Enter  any valid number 0,1 or 2 in the array" + e);;
        }
    }
}
