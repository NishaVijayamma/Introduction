package assignmentarrayTDD;

import java.util.Scanner;

public class FractionMain {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[]input = new int[2];
        input[0] = scan.nextInt();
        input[1] = scan.nextInt();
        Fraction fraction = new Fraction(input[0],input[1]);

        System.out.println(fraction.getDenominator());
        System.out.println(fraction.getNumerator());
        System.out.println(fraction.checkDenominator());


    }


}
