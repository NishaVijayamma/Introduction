package intro;

//Assignment2
/*En försäljare har delvis prestationslön. Han får 8000 kr per månad i grundlön och 9% av
försäljningssumman. Skapa ett program som beräknar lönesumman under en period.
Försäljningssumman ska läsas in.*/

import java.util.Scanner;       // import scanner class to get the user input

public class Assigment02 {
    public static void main(String[] args) {
        double basicSalary = 8000;  // Monthly salary without  commision
        Scanner myObj = new Scanner(System.in);  // Create a scanner object for entering the input
        System.out.println("Enter sales amount: ");

        double salesAmount = myObj.nextDouble();  // Read user input
        // System.out.println(salesAmount);
        // calculate the 9% of sales amount
        double salesPercent = salesAmount * .09;

        double totalSalary = salesPercent + basicSalary;
        System.out.println(" Final Salary is:" + totalSalary);


    }
}
