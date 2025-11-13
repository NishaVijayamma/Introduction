package Alternativ;
/*
Skapa ett program som läser in två tal och avgör och skriver ut om det första talet är jämnt
delbart med det andra talet.
 */
public class Assignment15 {
    public static void main(String[] args) {
        int number1= 10; // first number
        int number2 = 5;  // second number
        int result = number1% number2; // to check second number can be divisible by first

        if ( result == 0){
            System.out.println("First number is evenly divisible by second number");
        } else {
            System.out.println(" First number is not divisible by second");
        }

    }
}
