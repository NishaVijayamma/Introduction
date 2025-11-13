package Repetition;
/*
Skapa ett program som skriver ut n! (fakulteten). n ska läsas in.
Ex: 3! = 1 * 2 * 3 5! = 1 * 2 * 3 * 4 * 5
 */

import java.util.Scanner;

public class Assignment48 {
    public static void main(String[] args) {
        // Read the number to find the factorial
        Scanner scan =new Scanner(System.in);
        System.out.println(" Enter the factorial number n");
        // save the number to find the factorial
        int n = scan.nextInt();
        int ans =1;
        // loop until n
        for (int i =1;i<=n;i++) {
            // factorial , n! =n*(n-1)*(n-2)*.....*1
            ans = ans * i;
            System.out.println(ans);

        }
        //print the factorial
        System.out.println( "Factorial of n numbers is" +" " + ans);
    }
}
