package assignmentarray;

import java.util.Scanner;

public class Assignment68 {
    //En array med 10 inlästa tal finns. Fördubbla värdet på talen på varje plats i arrayn
    public static void main(String[] args) {
        // Read numbers using scanner class
        Scanner scan = new Scanner(System.in);
        int[] number = new int[10];
        //int value=0;
        // Loop for 10 numbers
        for(int i =0;i< number.length;i++){
            // store the values in the array number
            number[i] = scan.nextInt();
          number[i]*=2;
        }

        for(int i =0;i< number.length;i++) {
            System.out.println(number[i]);

        }
    }
}
