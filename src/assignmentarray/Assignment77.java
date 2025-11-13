package assignmentarray;

import java.util.Scanner;

public class Assignment77 {
    public static void main(String[] args) {
        //Skapa ett program som läser in 10 heltal till en array
        Scanner scan =new Scanner(System.in);

        int[]numbers = new int[10];
        for(int i=0;i< numbers.length;i++){
            numbers[i]= scan.nextInt();
        }
        // och sedan skriver ut talen baklänges.
        //Endast en array ska användas.

        for(int i= numbers.length-1;i>=0;i--){
            System.out.println(numbers[i]);

        }

    }
}
