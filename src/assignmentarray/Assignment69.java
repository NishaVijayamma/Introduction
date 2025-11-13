package assignmentarray;

import java.util.Scanner;

public class Assignment69 {
    //En array med 10 inlästa tal finns. Addera talet 2 till talen på indexplats 0, 2, 4,… i
    //arrayn
    public static void main(String[] args) {
        // Scanner class to read the numbers
        Scanner scan = new Scanner(System.in);
        //Create array to store 10 numbers
        int[]numbers = new int[10];
        // read numbers
        for(int i=0;i< numbers.length;i++){
            numbers[i] =scan.nextInt();
            // Check the index is even
            if (i%2==0){

                numbers[i]+=2;}
            else {
                numbers[i]+=0;
            }
            System.out.println(numbers[i]);
        }


    }

}
