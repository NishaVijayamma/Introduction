package exerciseArraysHashmap;

import java.util.ArrayList;
import java.util.Scanner;

public class NameArray {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        boolean isStop = false;
        ArrayList<String> names = new ArrayList<>();
        //Avsluta sparandet när man skriver stop
        while (!isStop) {
            String input =scan.nextLine();
            if ( input.equals("stop")){
                isStop =true;

            }else {
               // Spara namn som man läser in

                names.add(input);
                isStop =false;
            }
        }
        //Skriva ut alla namnen som har sparats
       // System.out.println(names);
        for ( int i =0; i<names.size() ;i++) {
            //Skriva över med ett nytt namn på första platsen i ArrayList
            names.set(0,"Ninu");
           // System.out.println(names.get(i));
            //Byta plats på första och sista namnet
            String first = names.get(0);// Spara första namn i "first"
            String last =names.get(names.size()-1); // Spara Sista namn i "last " variable
            names.set(0, last); // byta namn i första plats
            names.set(names.size()-1, first);
            System.out.println(names.get(i));

        }
    }
}
