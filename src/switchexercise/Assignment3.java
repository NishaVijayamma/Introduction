package switchexercise;
/*
        Skapa en enkel kalkylator som tar emot två tal
        och en operation (addition, subtraktion, multiplikation, division) från användaren.
        Använd en switch-sats för att bestämma vilken operation som ska utföras baserat på användarens input.

         */
import Exercis2.Calculator;
import java.util.Scanner;
public class Assignment3 {
    public static void main(String[] args) {

        Scanner scan =new Scanner(System.in);
        String  operation = scan.nextLine();
        int num1 =Integer.parseInt(scan.nextLine());
        int num2 = Integer.parseInt(scan.nextLine());

        Calculator  calculator = new Calculator(num1,num2);
        int result=0;
        switch ( operation){
            case "add":
               result= calculator.getsum();
                System.out.println(result);
                break;
            case "sub":
                result= calculator.getsub();
                System.out.println(result );
                break;
            case "mul":
                result = calculator.getmul( );
                System.out.println(result );
                break;
            case "div":
                if (num2!=0){
                    result = calculator.getdiv();
                System.out.println(result );
                }
                else{
                    System.out.println("Error");
                }
                break;
            default:
                System.out.println("wrong operation");

        }


    }
}
