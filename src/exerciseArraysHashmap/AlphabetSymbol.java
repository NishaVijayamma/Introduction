package exerciseArraysHashmap;

import java.util.HashMap;

public class AlphabetSymbol {
    private static String alfabet  = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private  static String symbols = "!?+#¤%&/()=@£${[]}^¨~<>|;:";
    private static HashMap<Character, Character> letterSymbol = new HashMap<>();
    private static HashMap<Character, Character> symbolLetter = new HashMap<>();


    public static void AlphabetSymbol(){
        for (int i = 0; i < symbols.length(); i++) {
            char alfa = alfabet.charAt(i);
            char symb= symbols.charAt(i);
            letterSymbol.put(alfa, symb);
            symbolLetter.put(symb,alfa);

        }

    }

   public static String getSymbols(String inputString){
        AlphabetSymbol();

       //System.out.println(letterSymbol);
       String cryptedText ="";
       for(int i=0;i<inputString.length();i++){
           char inputChar =inputString.charAt(i);
           if (inputChar ==' '){
               cryptedText +=' ';
           }
           else {

               char symbol = letterSymbol.get(inputChar);
               cryptedText +=symbol;
           }

       }
           return cryptedText ;
   }
    public static String decrypt(String input){
        AlphabetSymbol();
        //System.out.println(letterSymbol);
        String decryptedText ="";
        for(int i=0;i<input.length();i++){
            char inputChar =input.charAt(i);
            char letter=symbolLetter.get(inputChar);
            decryptedText +=letter;
        }

        return decryptedText ;
    }

}
