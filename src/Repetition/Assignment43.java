package Repetition;
/*
Beräkna och skriv ut summan av de jämna heltalen från 2 till 30.
 */
public class Assignment43 {
    public static void main(String[] args) {
        // Calculate the sum of even whole numbers from 2 to 30
        // loop to find the even numbers between 2 to 30
        int evenSum =0;
        for(int i=2; i<= 30;i++){
            System.out.println(i);
            // sum of even numbers
            evenSum = evenSum+2;
            System.out.println(" sum of even numbers are"+"  " + evenSum);

        }


    }
}
