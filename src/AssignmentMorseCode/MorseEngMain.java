package AssignmentMorseCode;

import java.util.Scanner;

public class MorseEngMain {
    public static void main(String[] args) {
        MorseEngLogic morseEng =new MorseEngLogic();
        Scanner scan =new Scanner(System.in);
        System.out.println(" Do you want to enter Morsecode or English as input");
        String input =scan.nextLine();
        if (input.equals("English"))
        {
            String inputEng =scan.nextLine();
            System.out.println(morseEng.engToMorseCode(inputEng));
        } else if (input.equals("Morse"))
        {
            String inputMorse =scan.nextLine();
            System.out.println(morseEng.morseToEng(inputMorse));
        }
        else {
            System.out.println("Invalid input");
        }
    }
}
