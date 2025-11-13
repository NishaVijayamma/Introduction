package assignmentarray;

import java.util.Scanner;

public class Assignment71 {
    public static void main(String[] args) {
        /*
        En array med 50 inlästa tal finns.
        Ta reda på och skriv ut hur många tal som är större än
        det första talet.
         */
        Scanner scan = new Scanner(System.in);
        // intialize count to get the total number
        int count =0;
       // Create array
        int[] numbers = new int[10];
        numbers[0] = scan.nextInt();
        // Loop 10 times
        for(int i=1;i <numbers.length;i++){
            //Read numbers
            numbers[i]= scan.nextInt();
            if (numbers[0]<=numbers[i]){
                count++;
            }
            else{
                count=count;
            }

        }
        System.out.println("Total number of numbers that are greater than the first number is="+count);
    }
}
