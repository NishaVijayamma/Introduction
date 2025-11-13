package Alternativ;
/*
Skapa ett program där värden på variablerna X och Y läses in. Tilldela variabel A
värdet 2 om X är större än 5 + Y, annars tilldela A värdet 5. Skriv ut variabeln A.
 */

import java.sql.SQLOutput;
import java.util.Scanner;

public class Assignment18 {
    public static void main(String[] args) {
        // Read values for X and Y
        Scanner scan1 = new Scanner(System.in);
        System.out.println(" Enter value  for x: ");
        Scanner scan2 = new Scanner(System.in);
        System.out.println(" Enter value  for y: ");
        //Read the value of x
        int x = scan1.nextInt();
        //Read the value of y
        int y = scan2.nextInt();
        // Assign the value 2 to A if x> 5+y else 5 to A
        int A;
        if (x> (5+y)){
             A = 2;
        }
        else A = 5;
        // Print the variable A
        System.out.println(A);


    }
}
