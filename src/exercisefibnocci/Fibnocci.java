package exercisefibnocci;

import java.util.Scanner;

public class Fibnocci {
    public static void main(String[] args) {
        boolean incorrectFibnocci =true;
        while (incorrectFibnocci) {


            Scanner scan = new Scanner(System.in);
            System.out.println(" write the order of fibnocci you want");
            try {
                int number = Integer.parseInt(scan.nextLine());
                int[] fibnocci = new int[40];

                fibnocci[0] = 1;
                fibnocci[1] = 1;

                for (int i = 2; i < 40; i++) {
                    fibnocci[i] = fibnocci[i - 1] + fibnocci[i - 2];
                }
                System.out.println("This corresponds to:  ");
                System.out.println(fibnocci[number - 1]);
                incorrectFibnocci = false;

            }catch (ArrayIndexOutOfBoundsException e){
                incorrectFibnocci =true;
                System.out.println("please write a number between 1-40 andd don't make it high or  low");
            }catch (NumberFormatException e){
                incorrectFibnocci =true;
                System.out.println("please write a number between 1-40 and don't write in decimal or text");
            } catch (Exception e) {
                incorrectFibnocci =true;
                System.out.println("please write a number between 1-40");
            }
        }
    }
}
