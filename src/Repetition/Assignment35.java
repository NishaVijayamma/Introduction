package Repetition;
/*
Skapa ett program som beräknar och skriver ut kvadraterna för talen 1 till 9.
 */

//import java.util.Scanner;

public class Assignment35 {
    public static void main(String[] args) {
        // print the squares of numbers 1 to 9
        // here the number is i
        //Scanner scan = new Scanner(System.in);
        System.out.print("Squares of numbers one to nine:" );
        //for( int i= scan.nextInt();i<10;i++){
        for( int i=1;i<10;i++){
            int square =i*i;

            System.out.print( square +(" "));
        }

    }
}
