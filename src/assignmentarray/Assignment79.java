package assignmentarray;

import java.util.Scanner;

public class Assignment79 {
    public static void main(String[] args) {
        /*
        Skapa ett program som läser in siffrorna i ett bråk till en array med två platser. Det är inte
vanligt att man låter nämnaren vara negativ. Om så är fallet ska bråket ändras så att
nämnaren blir positiv
         */
        Scanner scan = new Scanner(System.in);
        //Skapa ett program som läser in siffrorna i ett bråk till en array med två platser


        int[] fraction = new int[2];

            System.out.println("Enter numerator");
            fraction[0] = scan.nextInt();
            System.out.println("Enter denominator");
            fraction[1] = scan.nextInt();

        // Det är inte
        //vanligt att man låter nämnaren vara negativ. Om så är fallet ska bråket ändras så att
        //nämnaren blir positiv

            if (fraction[1]  < 0) {

            fraction[1]  =-fraction[1] ;

            }


            System.out.println(fraction[0]+"/"+fraction[1]);

        scan.close();
    }


}
