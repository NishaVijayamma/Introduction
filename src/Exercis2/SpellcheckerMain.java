package Exercis2;

import java.util.Scanner;

public class SpellcheckerMain {
    public static void main(String[] args) {

        // Create an object for class Spellcheck
        Spellchecker spellCheck =new Spellchecker();
        // Print all the words on command line
        System.out.println("Print first word on command line" + " " +spellCheck.getWord1());
        System.out.println("Print second word on command line" + " "+spellCheck.getWord2());
        System.out.println("Print third word on command line" + " "+spellCheck.getWord3());


        // User write the words using scanner class
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the first word");
        String first = scan.nextLine();// save the first word in first
        System.out.println("Enter the second word");
        String second = scan.nextLine();//save the second word in second
        System.out.println("Enter the third word");
        String third = scan.nextLine();//save the second word in third

        // call the function for checking the words given by user and words on screen
        spellCheck.checkWords( spellCheck.getWord1(),first);
        spellCheck.checkWords( spellCheck.getWord2(),second);
        spellCheck.checkWords( spellCheck.getWord3(),third);
        // print the number of points
        System.out.println("Total number of points" +" "+ spellCheck.getPoint());






    }
}
