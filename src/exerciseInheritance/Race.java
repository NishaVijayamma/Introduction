package exerciseInheritance;

import java.util.Scanner;

public class Race {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println(" Enter the speed of car");

        // create object
        Car car = new Car();
        car.speed =scan.nextInt();
        // call speed method and print the speed
        car.showSpeed();
        // increment the speed
        System.out.println(" Enter the speed to increment");
        // call the method to increase speed
        car.increaseSpeed(scan.nextInt());
        // call and  print the speed
        car.showSpeed();

        // Bicycle
        Bicycle cycle = new Bicycle();
       System.out.println(" Enter the cycle speed");
        cycle.speed = scan.nextInt();
        System.out.println("Enter the total gears");
        cycle.nbrOfGears(scan.nextInt());
        System.out.println("Select a gear");
        cycle.selectGear(scan.nextInt());
        System.out.println("Enter the force");
        cycle.increaseSpeed(scan.nextInt());
        cycle.showSpeed();

    }
}
