package Repetition;
/*
En man erbjuds ett ovanligt riskfyllt arbete. Lönesättningen är också ovanlig. För första
dagen erbjuds han 1 öre, för andra dagen 2 öre, för tredje dagen 4 öre osv. Lönen
fördubblas alltså varje dag. Skapa ett program som beräknar hur många dagar mannen måste
arbeta för att tjäna en miljon kronor.
 */

public class Assignment46 {
    public static void main(String[] args) {
        // salary per day
        int salarytoday =1;// ore
        int million = 100000000;
        int day =0;
        // sum of the salary in öre(1 kr =100 öre)
        int totalSalary=0;
        // Loop until the totalSalary is 1 million
        while (totalSalary <=million){

            totalSalary =totalSalary + salarytoday;
            //Salary doubled per day
            salarytoday = salarytoday *2;
            // increment the day
            day =day+1;

        }
        // Print how many days
        System.out.println(" Number of days to get 1 million is  "+ day);

    }
}
