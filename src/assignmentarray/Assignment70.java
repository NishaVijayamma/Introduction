package assignmentarray;

import java.util.Scanner;

public class Assignment70 {
    public static void main(String[] args) {
        //En array med 10 inlästa tal finns. Ta reda på och
        // skriv ut hur många tal som är positiva.
        Scanner scan = new Scanner(System.in);
        // Create array
        int[]numbers = new int[10];
        // to print how many numbers are positive
        int count=0;
        // Loop 10 times
        for(int i=0;i<10;i++){
            // Read 10 numbers
            numbers[i]= scan.nextInt();
            // Check the number is positive
            if (numbers[i]>0){
                // if it is positive increment the count
                count++;
            }
            else {
                count=count;
            }
        }
        System.out.println("Total number of positive numbers are = " +count);


    }
}
