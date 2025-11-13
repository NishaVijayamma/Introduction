package exercise6;

import java.util.Scanner;

public class Randomassignment1 {
    public static void main(String[] args) {
        /*
        Skapa ett program som genererar och skriver ut
         ett slumpmässigt heltal mellan 0 och ett av användaren angivet tal n.

         */
        Scanner scan = new Scanner(System.in);
        int min =0;
        int n = scan.nextInt();
        int range = n- min +1;

        // generate random numbers from min to n

            int rand = (int) (Math.random() * range) + min;

    }

}
