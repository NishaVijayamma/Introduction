package exerciseInheritance;


import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean valid = false;
        while (true) {
            try {

                if (name().equals("stop")) {

                    break;
                }


                Frog frog1 = new Frog(name(), age(), 7);

                frog1.getName();
                frog1.getAge();
                frog1.behaviour(2);
                // frog1.getBehaviour( 2,3);
                frog1.getFood();

            }catch(InputMismatchException ime){
                System.out.println(" Enter a valid number "+ime);
            }
            catch(Exception e){
                System.out.println("Error");
            }
            Dog dog1 = new Dog(name(), age(), "puppy");
            dog1.getName();
            //dog1.getAge();
            dog1.behaviour();


        }


    }



static private String name() {
    Scanner scan = new Scanner(System.in);
    System.out.println("Enter name");
    return scan.nextLine();
}

static private int age() {
    Scanner scan = new Scanner(System.in);
    System.out.println("Enter  Age");
    return scan.nextInt();
}
}
