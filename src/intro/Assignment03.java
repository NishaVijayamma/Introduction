package intro;
/*Skapa ett program som läser in antal timmar, beräknar och skriver ut hur mycket det
blir omvandlat till minuter resp sekunder.*/



public class Assignment03 {
    public static void main(String[] args) {
         //input time in hrs
        int timeInHour =2;

        // convert hour to minutes
        int timeInMinutes = timeInHour  *60;
        System.out.println("Converted time in minutes: " + timeInMinutes);

        //convert hour to seconds
        int timeInSeconds =timeInHour *60*60 ;
        System.out.println(" Converted time in seconds:" + timeInSeconds);

    }
}
