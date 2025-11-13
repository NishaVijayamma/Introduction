package switchexercise;

import java.util.Scanner;

public class Assignment2 {
    public static void main(String[] args) {
        /*
        Låt användaren ange en månad (exempelvis januari, februari etc.)
        och använd en switch-sats för att skriva ut vilken årstid det är
         */
        Scanner scan = new Scanner(System.in);
        String month = scan.nextLine();

        switch(month){

            case "December","January", "February":
                System.out.println("Winter");
                break;

            case "March","April","May":
                System.out.println("Spring");
                break;

            case "June","July", "August":
                System.out.println("Summer");
                break;
            case "September","October", "November":
                System.out.println("Autumn");
                break;
            default:
                System.out.println("Enter correct month");


        }

    }
}
