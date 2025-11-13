package assignmentarray;

import java.util.Scanner;

public class Assignment80 {
    public static void main(String[] args) {
        /*
        Skapa ett program som läser in siffrorna i ett bråk till en array med två platser. Algoritmen
ska se till att bråket förkortas så långt som möjligt.
Ex: Om siffrorna i bråket är 6 och 12 ska det lagras i arrayn som 1 och 2.
Tips: Ta reda på SGD (största gemensamma divisor). I exemplet är SGD 6.
         */


        Scanner scan = new Scanner(System.in);
       // Skapa ett program som läser in siffrorna i ett bråk till en array med två platser.
        int[] fraction = new int[2];

        System.out.println("Enter numerator");
        fraction[0] = scan.nextInt();
        System.out.println("Enter denominator");
        fraction[1] = scan.nextInt();

        if (fraction[1]!=0){
            int temp =fraction[1];
            fraction[1] = fraction[0]%fraction[1];
            fraction[0]=temp;
        }
        int gcd = fraction[0];
        System.out.println(gcd);
        System.out.println( fraction[0]/gcd+ "/"+fraction[1]/gcd);
    }
}