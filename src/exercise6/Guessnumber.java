package exercise6;

import java.util.Scanner;
  /*
        Skriv ett "Gissa talet"-spel där datorn väljer ett slumpmässigt tal mellan 1 och 100, och användaren
         får gissa vilket tal det är. Programmet ska ge feedback om gissningen är för hög eller för låg.
          Användaren gissar tills den har gissat rätt tal
         */

public class Guessnumber {
    public static void main(String[] args) {

        //  datorn väljer ett slumpmässigt tal mellan 1 och 100
        int min =1;
        int max =100;
        int range = max-min +1;
        int counter =1;
        //Skriv ett "Gissa talet"-spel
        int guessNumber = (int) (Math.random() * range) + min;

        //användaren får gissa vilket tal det är
        Scanner scan = new Scanner(System.in);
        int userNumber = scan.nextInt();

        //Användaren gissar tills den har gissat rätt tal
        while (guessNumber!=userNumber ){
           // Programmet ska ge feedback om gissningen är för hög eller för låg.

            if ( userNumber<guessNumber){
                System.out.println("Guess is too low");
            }
            else if (userNumber>guessNumber){
                System.out.println("Guess is too high");
            }

            userNumber =scan.nextInt();
            counter++;

        }
        // user Number
        System.out.println("Guess number is correct="+ userNumber);
        System.out.println("Number of guess"+counter);
    }
}
