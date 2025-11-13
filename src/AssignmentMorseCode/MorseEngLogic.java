package AssignmentMorseCode;

import java.util.HashMap;

public class MorseEngLogic {

    private HashMap<Character, String> engToMorse = new HashMap<>();
    private HashMap<String, Character> morseToEng = new HashMap<>();
// constructor
    public MorseEngLogic() {
        addMorse('A', ".-");
        addMorse('B', "-...");
        addMorse('C', "-.-.");
        addMorse('D', "-..");
        addMorse('E', ".");
        addMorse('F', "..-.");
        addMorse('G', "--.");
        addMorse('H', "....");
        addMorse('I', "..");
        addMorse('J', ".---");
        addMorse('K',"-.-");
        addMorse('L',".-..");
        addMorse('M',"--");
        addMorse('N',"-.");
        addMorse('O',"---");
        addMorse('P',".--.");
        addMorse('Q',"--.-");
        addMorse('R',".-.");
        addMorse('S',"...");
        addMorse('T',"-");
        addMorse('U',"..-");
        addMorse('V',"...-");
        addMorse('W',".--");
        addMorse('X',"-..-");
        addMorse('Y', "-.--");
        addMorse('Z',"--..");

    }

    public void addMorse(char alpha, String morse) {
        engToMorse.put(alpha, morse);
        morseToEng.put(morse, alpha);
    }
    //To return morse code for one alphabet
    public String getMorse(char alpha) {
        return engToMorse.get(alpha);
    }
    // To return  alphabet for morse code
    public char getAlphabet(String morse) {
        morse = morse.trim();
        return morseToEng.get(morse);
    }
    // Method to return  Morse code from a sentence or a word
    public String engToMorseCode(String text){
        // to remove extra spaces in the text input
        text =text.replace(" ","");
        String code ="";
        // loop through each letter in the String text
        for(char c: text.toCharArray() ){
            // if the hashmap contains that key then get the value
            if (engToMorse.containsKey(c)){
                // to get space add an extra space at the end
                code = code.concat(engToMorse.get(c)).concat( " ");
            }
            else{ return "Invalid input";}
        }
        return code.trim(); // removes last unwanted space
    }
    // Method to return word or sentence from morse Code
    public String morseToEng(String morse){
        String text ="";
        // Split the morse input by spaces
        String[] codeLetters = morse.split(" ");
        for (String m: codeLetters ){
            if(morseToEng.containsKey(m)){
                text = text.concat(String.valueOf(morseToEng.get(m)));
            }

            else{ return "Invalid input";}
        }

        return text;


    }

}
