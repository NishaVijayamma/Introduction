package switchexercise;
import java.util.Scanner;
   /* Skapa ett program där användaren matar in en siffra (1-7)
        och programmet använder en switch-sats
        för att skriva ut motsvarande dag i veckan (1 är Måndag, 2 är Tisdag, etc.).
         */
public class Assignment1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int numbers = scan.nextInt();
        switch(numbers){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case  3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Enter correct number");
        }

    }
}
