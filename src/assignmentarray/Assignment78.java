package assignmentarray;

import java.util.Scanner;

public class Assignment78 {
    public static void main(String[] args) {
        //Skapa ett program som läser in siffrorna i ett bråk (täljare och nämnare) till en array med
        //två platser.
        Scanner scan = new Scanner(System.in);
        // Skapa en array med två platser
        int[] number = new int[2];
        //Skapa ett program som läser in siffrorna i ett bråk form
        number[0] = scan.nextInt();
        number[1]= scan.nextInt();


        // Eftersom det är otillåtet att ha 0 i nämnaren ska ett felmeddelande skrivas ut  om så är fallet.

        if (number[1] == 0) {
            System.out.println("Error");
        } else {
            System.out.println(number[0]+"/"+number[1]);
        }

    }


}





