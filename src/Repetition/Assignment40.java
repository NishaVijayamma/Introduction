package Repetition;
/*
Skapa ett program som beräknar och skriver ut svaret för funktionen :
 f (x)= 3x
3 -5x
2 + 2x - 20
Algoritmen ska skriva ut alla värden när x är ett heltal mellan -10 och 10. Dvs x antar
värdet -10 och ökar med ett till värdet blir 10
 */

public class Assignment40 {
    public static void main(String[] args) {
        // value of x increases from - 10 to +10 and print the function when x is between +10 and-10

        for (int x= -10; x <=10; x++){
            int func_1 = 3*x;
            int func_2 =3-5*x;
            int func_3 = 2+2*x-20;
            System.out.println( func_1  + " " +   func_2  + " " +  func_3 );
        }
    }
}
