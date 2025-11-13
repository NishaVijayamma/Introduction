package Exercis2;

import java.util.Scanner;

public class Calculatormain {
    public static void main(String[] args) {
        // Read the number using scanner class
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the first number");
        int number1 = scan.nextInt();// save the first number in number1
        System.out.println("Enter the second number");
        int number2 = scan.nextInt();//save the second number in number2
        // Create the object 'number'
        Calculator calculator1 = new Calculator(number1, number2);
     /*   // call the function for addition,sub,mul,div in the class Calculator
        calculator1.printAddition();
        number.printSubtraction();
        number.printmul();
        number.printDiv();

      */
        Calculator calculator2 = new Calculator(calculator1.getsum(), calculator1.getmul());

        System.out.println(" Sum of two numbers in calculator1 are ="  + calculator1.getsum());
        System.out.println(" Subtraction of two numbers" + " " + calculator1.getsub());
        System.out.println(" Multiplication  of two numbers" + " " + calculator1.getmul());
        System.out.println(" Division of two numbers" + " " + calculator1.getdiv());
        System.out.println(" Sum of two numbers in calculator2" + " " + calculator2.getsum());




    }
}












