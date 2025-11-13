package Repetition;
/*
.Skapa ett program som räknar ut hur mycket man har på banken under vart och ett av de
följande 10 åren om man sätter in 1000 kr. Räntan ska läsas in och är densamma för alla
åren.
 */

import java.util.Scanner;

public class Assignment36 {
    public static void main(String[] args) {
        // calculate the interst for 10 years if you deposit 1000 kr.Interest rate is same for all years
        // Interest = principalamount * interest rate
        Scanner scan =new Scanner(System.in);
        System.out.println(" enter the interest rate:");
        double principalAmount = 1000;
        double interestRate  =  scan.nextDouble(); // Read the interest rate
         double noOfYears =10;
         double interest;
// Loop to calculate the total amount for every year
         for( int i =1;i <=noOfYears;i++){
             interest = principalAmount * interestRate  ;
              principalAmount = interest + principalAmount;
             System.out.println(  "Year " +  i +" "  +(int)principalAmount );
         }
    }
}
