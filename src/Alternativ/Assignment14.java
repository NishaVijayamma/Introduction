package Alternativ;
/*
Skapa ett program som läser in ett tal och skriver ut om det är udda eller jämnt.
 */


public class Assignment14 {
    public static void main(String[] args) {

        //  number
        int number1 = 9 ;

        // Check the number is even or odd, if it is even  then print the number is even else print odd
        int eveOdd = number1 % 2;
        if (eveOdd == 0) {

            System.out.println("Number is even");
        }
        else {
            System.out.println(" Number is odd ");
        }

    }
}
