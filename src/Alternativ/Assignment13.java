package Alternativ;
/*
Skapa ett program som läser in ett tal och skriver ut om det är jämnt. (Använd
modulooperatorn)
 */
import java.util.Scanner; // import scanner class to get the user input


public class Assignment13 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter number");

        //First number
        int number1 = scan.nextInt();

        // Check the number is even, if the remainder is 0  then print the number is even
        int even = number1 % 2;
        if (even == 0) {

            System.out.println("Number is even");
        }
        else
            System.out.println(" Number is not even");


    }
}
