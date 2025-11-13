package exerciseFood;

import java.util.Scanner;

public class Restaurant {
    public static void main(String[] args) {
       /* Sausage s = new Sausage();
        s.serve();
        s.order();


        // overwriting
         Meal m = new Sausage();
         m.order();
         m.serve();*/
        // Skapa en array av meal

        Scanner scan =new Scanner(System.in);


        Meal[] meals = new Meal[5];
         for ( int i =0; i <meals.length; i++){
             System.out.println(" What is your order?");
              String food = scan.nextLine();
              if ( food.equals ("icecream")) {
                  meals[i] = new Icecream();
                  System.out.println("Do you want sprinkles ?Y/N");
                  if (scan.nextLine().equals("Y")){
                      ((Icecream) meals[i]).addSprinkles();
                  }
              }else {
                  meals[i] = new Sausage();
                  System.out.println("Do you want ketchup ?Y/N");
                  if (scan.nextLine().equals("Y")){
                      ((Sausage) meals[i]).addKetchUp();
                  }
              }
         }

        // Se till så att följande kod går att köra
        for( int i =0; i< meals.length; i++)
        {
            meals[i].kindOfFood();
            meals[i].serve();
        }
        int totalPrice =0;
        for( int i =0; i< meals.length; i++)
        {
            totalPrice = meals[i].getPrice();
        }
        System.out.println( totalPrice);
    }



}
