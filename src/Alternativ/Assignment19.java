package Alternativ;
/*
En anställd som har timlön får, när arbetstiden överstiger 40 tim en vecka,
övertidsbetalning för tiden utöver 40 tim med 1½ tim. Skapa ett program som läser in
en anställds timlön och en veckas arbetstid. Den totala veckolönen ska beräknas och
skrivas ut.
 */

import java.util.Scanner;

public class Assignment19 {
    public static void main(String[] args) {
        // Read the employee's hourly wage and working time for 1 week.
        Scanner scan1 = new Scanner(System.in);
        System.out.println("Enter the employee's hourly wage: ");
        Scanner scan2 = new Scanner(System.in);
        System.out.println("Enter the employee's  one week working time: ");

        double wage = scan1.nextDouble();
        double workTime = scan2.nextDouble();
        double weekHours =40;
        double totalWage;



        if (workTime> weekHours) {
            // find the overtime
            double overTime = workTime- weekHours;
            // normal hour wage + overtime wage for every 90 minutes is total wage
            totalWage = (wage* weekHours) + (wage* overTime*90);

        }
        else {
            totalWage =wage* weekHours;

        }

        System.out.println("Total weekly wage is :" + totalWage );



    }
}
