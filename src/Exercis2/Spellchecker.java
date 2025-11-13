package Exercis2;

public class Spellchecker {
    // Attribute for words displayed on the screen
   private String word1 = "Apple";
   private String word2 = "Orange";
   private String word3 = "Grapes";
   // Attribute for points for correct word
   private int point =0;


    // Method to print the words from the screen to command line
    public String getWord1(){
        return word1;
    }
    public String getWord2(){
        return word2;
    }
    public String getWord3(){
        return word3;
    }

    // Method to check the words from the screen and user written word are right
    public void checkWords( String correctWord, String userWord){

        // if the words are correct then increment the point
        if ( correctWord.equals(userWord)){
            point++;
        }
    }

    // method for total point

    public int getPoint() {
        return point;
    }
}
