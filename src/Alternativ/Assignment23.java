package Alternativ;

import java.util.Scanner;

public class Assignment23 {
    /*Skapa ett program som testar om ett inläst tal är jämnt delbart med 3 men inte med 30. I
    så fall ska talet divideras med 3.*/
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the value");
        double num = scan.nextDouble();
       double answer = num/3;// save the answer if the number is divisible by 3
        if(num%3 ==0 && num % 30!=0)  // number should be divisible by 3 means remainder 0 and number not divisible by 30
        {
            System.out.println( "Answer is " + answer);}// if the above condition satisfied then print the  quotient of num divisible by 3
            else{
                System.out.println(" number is not divisible "); // if the condition not satisfied then it prints  number is not divisible
            }


    }
}
