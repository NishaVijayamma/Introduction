package assignmentarray;

import java.util.Scanner;

public class Assignment75 {
    public static void main(String[] args) {
        //En array med 50 inlästa tal finns.
        Scanner scan =new Scanner(System.in);
        int[]numbers = new int[10];
        for(int i=0; i< numbers.length;i++){
            numbers[i]=scan.nextInt();
        }

        // Beräkna och skriv ut summan av alla positiva tal
        //och summan av alla negativa tal i arrayn
        int sumPositive=0;
        int sumNegative=0;
       for(int i=0;i< numbers.length;i++){
           if(numbers[i]>0){
               sumPositive+=numbers[i];
           }
         // else if(numbers[i]<0){
           else{
               sumNegative+=numbers[i];
           }
       }
        System.out.println(sumPositive );
        System.out.println(sumNegative);
    }

}
