package exerciseArraysHashmap;

import java.util.HashMap;
import java.util.Scanner;

/*
Skapa en HashMap för att lagra namn och ålder.
Lägg till några namn och deras motsvarande ålder.
 */
public class NameAgeMain {
    public static void main(String[] args) {
        HashMap<String, Integer>nameAge = new HashMap<>();
        nameAge.put("Lilly",20);
        nameAge.put("Silly",40);
        nameAge.put("Milly",30);
        nameAge.put("Tilly",50);
        //System.out.println("Age is"+ nameAge.get("Milly"));
        /*
        Uppdatera programmet så att det skriver ut åldern
        på det namn man har läst in med Scanner och
        som matchar namn lagrade i din HashMap
         */
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();

            if (nameAge.containsKey(name)){
                System.out.println(nameAge.get(name));
            }
            else {
                System.out.println("Name is not valid");
            }


    }
}
