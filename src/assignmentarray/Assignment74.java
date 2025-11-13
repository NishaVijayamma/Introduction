package assignmentarray;

import java.util.Scanner;

public class Assignment74 {
    public static void main(String[] args) {
        //En array med 50 inlästa tal finns.

        Scanner scan = new Scanner(System.in);
        int[]numbers =new int[10];
        for(int i=0;i<numbers.length;i++){
            numbers[i]= scan.nextInt();
        }
        // Leta upp det största och det minsta talet i arrayn och
        int min =numbers[0];;
        int max=numbers[0];

        for(int i=1;i< numbers.length;i++){

            if (numbers[i]>max){
                max =numbers[i];

            }
            if (numbers[i]< min){
                min=numbers[i];
            }

        }
        //skriv ut dem.
        System.out.println(min+" "+max);
    }
    }

