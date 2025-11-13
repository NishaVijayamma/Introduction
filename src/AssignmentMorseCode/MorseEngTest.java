package AssignmentMorseCode;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

public class MorseEngTest {
    @Test
    public void alphabet(){
        MorseEngLogic engMorse = new MorseEngLogic();
        engMorse .addMorse ('A',".-");
        engMorse .addMorse ('B',"-...");
        assertEquals(".-",engMorse.getMorse('A'));
        assertEquals("-...",engMorse.getMorse('B'));
        System.out.println(engMorse.getMorse('A'));
        System.out.println(engMorse.getMorse('B'));
    }
    @Test
    public void morse(){
        MorseEngLogic engMorse = new MorseEngLogic();
        engMorse .addMorse ('A',".-");
        engMorse .addMorse ('B',"-...");
        assertEquals('A',engMorse.getAlphabet(".-"));
        assertEquals('B',engMorse.getAlphabet("-..."));
        System.out.println(engMorse.getAlphabet(".-"));
        System.out.println(engMorse.getAlphabet("-..."));

    }

    @Test
    public void engToMorseWord(){
        MorseEngLogic engMorse = new MorseEngLogic();

        assertEquals(".... . .-.. .-.. ---",engMorse.engToMorseCode("HELLO"));
        System.out.println(engMorse.engToMorseCode("HELLO"));
    }
    @Test
    public void engToMorseText(){
        MorseEngLogic engMorse = new MorseEngLogic();

        assertEquals(".... . .-.. .-.. --- .-- --- .-. .-.. -..",engMorse.engToMorseCode("HELLO WORLD"));
        System.out.println(engMorse.engToMorseCode("HELLO WORLD"));

    }
    @Test
    public void morseToEngWord(){
        MorseEngLogic engMorse = new MorseEngLogic();

        assertEquals("HELLO",engMorse.morseToEng(".... . .-.. .-.. ---"));
        System.out.println(engMorse.morseToEng(".... . .-.. .-.. ---"));

    }
    @Test
    public void morseToEngSentenceWithNoSpace(){
        MorseEngLogic engMorse = new MorseEngLogic();

        assertEquals("HELLOWORLD",engMorse.morseToEng(".... . .-.. .-.. --- .-- --- .-. .-.. -.."));
        System.out.println(engMorse.morseToEng(".... . .-.. .-.. --- .-- --- .-. .-.. -.."));

    }

    @Test
    public void engToMorseInvalidInputs(){
        MorseEngLogic engMorse = new MorseEngLogic();
        assertEquals("Invalid input",engMorse.engToMorseCode("123*"));
        assertEquals("Invalid input",engMorse.engToMorseCode("hello"));
        assertEquals("Invalid input",engMorse.engToMorseCode("null"));
        System.out.println(engMorse.engToMorseCode("hello"));
        System.out.println(engMorse.engToMorseCode("123*"));
    }
    @Test
    public void morseToEngInvalidInputs(){
        MorseEngLogic engMorse = new MorseEngLogic();

        assertEquals("Invalid input",engMorse.morseToEng("hello"));
        assertEquals("Invalid input",engMorse.morseToEng("123*."));
        System.out.println(engMorse.morseToEng("hello"));
        System.out.println(engMorse.morseToEng("123*."));

    }

}
