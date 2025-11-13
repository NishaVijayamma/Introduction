package Iteration2;
/*
Skapa ett program som läser in 10 positiva tal och bestämmer vilket tal som är störst
och vilket som är näst störst. Utnyttja två variabler big och nextbig där de största och det näst
största av de hittills lästa talen finns
 */
import java.util.Scanner;

public class Assignment64 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the 10 positive numbers");

        int count=0;
        // initialize largest number and second largest number as 0
        int big =0;
        int nextBig =0;

        while( count<10){
            //Read numbers
            int  number = scan.nextInt();
            //  if the number > largest
            if (number> big) {
                // largest number is assigned to second largest
                nextBig=big;
                // number is assigned to largest number
               big = number;
            }

            //increment count
            count++;


        }
        System.out.println(" Scond largest number is =" + nextBig+"Largest numbert is ="+ big );

    }
}
