package exerciseexceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercise12 {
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
        System.out.println("Enter the index number");
        try {
            int index = scan.nextInt();
                System.out.println("Integer numbers are" + numbers[index]);

            }catch(ArrayIndexOutOfBoundsException aiobe){
            System.out.println("Enter a value with in the array length" + aiobe);
            scan.next();

        }
    }

}
