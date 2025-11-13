package assignmentarray;

import java.util.Scanner;

public class Assignment76 {
    public static void main(String[] args) {
        //En array med 10 inlästa tal finns.
        Scanner scan = new Scanner(System.in);
        int[]numbers = new int[10];
        for(int i= 0;i< numbers.length;i++){
            numbers[i]= scan.nextInt();
        }
        // Lägg över dessa tal i en annan array så att talen
        int[]second = new int[10];
        //kommer i omvänd ordning
        for(int i= 0;i<second.length;i++){
            second[i]= numbers[9-i];

        }
        for(int i= 0;i<second.length;i++){

            System.out.println(second[i]);
        }


    }
}
