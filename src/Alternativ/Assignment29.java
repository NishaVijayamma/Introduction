package Alternativ;
/*
Skapa ett program som beräknar ankomsttiden för ett tåg. I inmatningsrutan finns
följande:
 tidpunkt i timma och minut för avgången (t ex 12 41)
 körtid i timma och minut (t ex 3 47)
I utmatningsrutan ska klockslaget för ankomsttiden skrivas. Om midnatt passeras ska det
även skrivas “NÄSTA DAG“ i utmatningsrutan.
 */


import java.util.Scanner;

public class Assignment29 {
    public static void main(String[] args) {
        // Read the  departure time and running time in hours and minutes

        Scanner time = new Scanner(System.in);
        System.out.println("Enter the departure time in hour and minutes:");
        // Save the departure time in hour
        int departureTimeHour = time.nextInt();
        //Save the departure time in minutes
        int departureTimeMinutes = time.nextInt();
        // Read the running time in hours and minutes

        System.out.println("Enter the running time in minutes and hours:");
        // Save the running time in hour
        int runningTimeHours = time.nextInt();
        // Save the running time in minutes
        int runningTimeMinutes = time.nextInt();


        // Total time in hours
        int totalTimeHours = departureTimeHour + runningTimeHours;
        //Total time in minutes
        int totalMinute = departureTimeMinutes +runningTimeMinutes;
        // Arrival time in hours and minutes
        // if the total minute is greater than 60 then divide the total minute by 60
        // Quotient of the division is added to the total minute. Here we save the quotient to the variabel remainderHour.
        //Remainder of the division is given to the totalMinute and this is the final arrival minute.
        int remainderHour =0;
        if (totalMinute >60) {
            remainderHour =totalMinute/60;
            totalMinute =  totalMinute%60;
        }
        // add the quotient remainderHour to the totaltime in Hours
        totalTimeHours = totalTimeHours +remainderHour;
            int arrivalHour =  totalTimeHours;

            // if the arrival time is greater than 24 then divide the arrival time by 24
         //and save the reamainder to the arrival time and print it as Next day
         if (arrivalHour> 24 ){
             arrivalHour =arrivalHour%24;
             System.out.println(" Next day and the time is  " +  arrivalHour + ":" + totalMinute);
         }
             else // if the arrival time <24 then print the arrival time and totalminutes
             {
             System.out.println(" Arrival Time" + arrivalHour + ":" + totalMinute);

             }






    }
}
