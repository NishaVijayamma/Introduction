package Repetition;
/*
Skapa ett program som läser in och skriver ut ett tecken i taget tills en * skrivs in.
 */


import java.util.Scanner; // import scanner class to get the user input

public class Assignment34 {
    public static void main(String[] args) {

        //Create a scanner object for entering the input characters
        Scanner scan = new Scanner(System.in);

        char c= ' ';
        System.out.println("Enter the character");

       // save  the character
       //  Print the character until c not equal to *
       while(c != '*'){
           System.out.println(c);
           c = scan.next().charAt(0);


       }
        System.out.println("  Character '*' entered program finished ");





    }
}

