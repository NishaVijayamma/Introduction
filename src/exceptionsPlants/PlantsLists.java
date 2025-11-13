package exceptionsPlants;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PlantsLists {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Plants[] plants = new Plants[5];

        int plantCount = 0;
        int inputMismatch = 0;


        while (plantCount < 5) {
            System.out.println("Enter plants name");
            String name = scan.nextLine();
            if (name.equals("stop")) {
                break;
            }
            double height = 0;
            boolean validHeight = false;
             while ( !validHeight){

                 try {
                     System.out.println("Enter height");
                     height = Double.parseDouble(scan.nextLine());
                     validHeight =true;
                 } catch (NumberFormatException nfe) {
                     System.out.println(" Write a number " +nfe);
                     inputMismatch++;

                 }

             }

            System.out.println(" Enter plantplace");
            String place = scan.nextLine();
            // object
            plants[plantCount] = new Plants(name, height, place );
            plantCount++;

        }

       for (int i = 0; i < plantCount; i++) {
           System.out.println(plants[i].getPlantProperties());

       }
        System.out.println( " Number of invalid height inputs"+inputMismatch);

    }
}
