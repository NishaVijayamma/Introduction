package exerciseArraysHashmap;

import java.util.Scanner;

public class AlphabetMain {
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        while (true) {
            String myword = "";
            System.out.println("Enter a word to encrypt");
            try{
                myword = scan.nextLine();
            } catch (Exception e) {
                System.out.println("Something went wrong");
            }
            if(myword.equals("stop"))break;

            String cryptedTest = AlphabetSymbol.getSymbols(myword);
            System.out.println(cryptedTest);
        }
    }
}
