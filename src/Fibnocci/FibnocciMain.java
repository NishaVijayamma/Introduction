package Fibnocci;

import java.util.Scanner;

public class FibnocciMain {
    public static void main(String[] args) {
        try {

            int myNum =input();
            System.out.println(Fibnocci.fibnocci(myNum));
        } catch (Exception e) {
            System.out.println("error");;
        }


    }
    public static int input(){
        Scanner scan =new Scanner(System.in);
       return scan.nextInt();
    }

}
