package assignmentarray;

import java.util.Scanner;

public class Assignment73 {
    public static void main(String[] args) {
        //En array med 50 inlästa tal finns. Beräkna och
        // skriv ut summan och medelvärdet av de 50
        //talen.
        Scanner scan = new Scanner(System.in);
        int sum=0;
        double mean=0;
        // Create array
        int[]numbers =new int[10];
        for(int i=0;i< numbers.length;i++){
            numbers[i] = scan.nextInt();
            sum+=numbers[i];
            mean=(double)sum/ numbers.length;

        }
        System.out.println(sum+" "+ mean);

    }
}
