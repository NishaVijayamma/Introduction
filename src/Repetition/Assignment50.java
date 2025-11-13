package Repetition;
/*
Skapa ett program som skriver ut multiplikationstabellen för ettans till nians tabell.
51.
 */

public class Assignment50 {
    public static void main(String[] args) {
        // variable n is for the number 1 to 10
        int n = 1;
        // Result of multiplication
        int product;
        // Loop until  9 for multiplication table
        while (n <= 9) {
            System.out.println(" multiplication table for" + n);
            // Loop for each  multiplication table up to 10
            for (int i = 1; i <= 10; i++) {
                // product of multiplication of each number
                product = n * i;
                // print the product
                System.out.println(product);
            }
            // increment the variable n after each iteration for the next  multiplication table
            n++;
        }
    }
}
