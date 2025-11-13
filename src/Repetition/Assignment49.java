package Repetition;
/*
49.Skapa ett program som beräknar f (x)= x ^ n (x upphöjt med n)
x och n ska läsas in.
 */

import java.util.Scanner;

public class Assignment49 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Enter the  value for x

        System.out.println("Enter the value for x");
        int x =scan.nextInt();
        System.out.println("Enter the value for n");
        int n = scan.nextInt();
        int total =1;
        //
            for(int i =0;i <n;i++){
                total=total*x;

            }
        System.out.println(total);
    }

}
