package assignmentarray;

import java.util.Scanner;

public class Assignment72 {
    public static void main(String[] args) {
        //En array med 50 inlästa tal finns. Bestäm och skriv ut index för det sista negativa talet i
        //arrayn. (Tips: Börja bakifrån i arrayn).
        Scanner scan = new Scanner(System.in);
        int index=0;
        // Create array
        int[] numbers = new int[10];
        //Loop 10 times
        for(int i=0;i< numbers.length;i++){
            numbers[i] = scan.nextInt();
        }
        /*

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[numbers.length - 1 - i] < 0) {
                System.out.println("sista negativet talet har index: " + (numbers.length - 1 - i));
                break;
            }
        }
         */
        for(int i=numbers.length-1;i >0;i-- ){
            if(numbers[i]<0){
                System.out.println("Index for the negative number is="+ i);
            break;
            }

        }

    }

}
