package Repetition;
/*
Beräkna och skriv ut produkten av de ojämna heltalen från 1 till 15. (D v s 1*3*5*…*15)
 */

public class Assignment47 {
    public static void main(String[] args) {
        //odd numbers from 1 to 15

        int product =1;
        for(int i=1;i<=15;i=i+2){
            product =product*i;

           // System.out.println( i);// odd numbers
            // print the product of odd numbers from 1 to 15
            System.out.println(product);

        }
    }
}
