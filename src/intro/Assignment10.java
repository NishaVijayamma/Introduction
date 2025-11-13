package intro;
/*
Sambandet mellan Fahrenheit och Celsius grader ges av formeln F=9C / 5 + 32.
Skapa ett program där en temperatur i Fahrenheit läses in och motsvarande temperatur
i Celsius skrivs ut.
 */
import java.util.Scanner; // import scanner class to get the user input
public class Assignment10 {
    // convert Fahrenheit to Celsius  C= (F-32)*5/9
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println(" Enter temperature in Fahrenheit");
        double fahren =scan.nextDouble();
        double celsius =(fahren-32)*5/9;
        System.out.println(" Temperature in Celsius:" + celsius);


    }
}
