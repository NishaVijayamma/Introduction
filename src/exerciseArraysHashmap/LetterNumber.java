package exerciseArraysHashmap;

import java.util.HashMap;
import java.util.Scanner;

public class LetterNumber {
    public static void main(String[] args) {
        String alfabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String symbols = "!?+#¤%&/()=@£${[]}^¨~<>|;:";
        // HashMap

        HashMap<Character, Character> letterSymbol = new HashMap<>();
        char alfa;
        char symb;
        for (int i = 0; i < symbols.length(); i++) {
            alfa = alfabet.charAt(i);
            symb = symbols.charAt(i);
            letterSymbol.put(alfa, symb);
        }

        System.out.println(letterSymbol.get('Z'));
        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine();
        char word;
        for (int i =0; i< input.length(); i++) {
            word = input.charAt(i);

            if (letterSymbol.containsKey(word)) {
                System.out.print(letterSymbol.get(word));
            }
        }
    }
}
