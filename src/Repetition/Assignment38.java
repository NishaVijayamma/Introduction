package Repetition;
/*
En kommun har gjort följande prognos för befolkningsutvecklingen de närmaste åren: -
Vid början av 2016 hade kommunen 26000 invånare.
- Antalet födda och avlidna under ett år uppskattas var 0.7 % resp 0.6 % av
befolkningen vid årets början.
- Antalet inflyttade och antalet utflyttade uppskattas till 300 resp 325 varje år.
Skapa ett program som beräknar kommunens uppskattade invånarantal i början av ett visst
år. Vilket år det gäller ska läsas in som indata till algoritmen.
 */

import java.util.Scanner;

public class Assignment38 {
    public static void main(String[] args) {
        // Read the year using scanner class
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the year:");
        int year =scan.nextInt();
        // Number of birth per year is 0.7%
        double birthRate = 0.007;
        // Number of deaths per year is 0.6%
        double deathRate =0.006;
        int startYear =2016;
        // Beginning of 2016 ,26000 was the population in the municipality
        int populationBeginning =26000;
        // No: of immigrants and emigrants every year
        int immigrants = 300;
        // No: of emigrants
        int emigrants =325;

        int totalPopulation =populationBeginning;
        if ( startYear < year){
            for (int i = startYear; i < year; i++){
                //based on total population birthperyear and deathperyear is updated
                int birthPerYear = (int)(totalPopulation *birthRate);
                int deathPerYear =(int)(totalPopulation* deathRate);
                totalPopulation =totalPopulation  +birthPerYear+immigrants- deathPerYear-emigrants;

            }

            System.out.println(" Number of populations in the beginning of each year after 2016:" +totalPopulation);
        }
        else {
            System.out.println("Error");
        }



    }
}
