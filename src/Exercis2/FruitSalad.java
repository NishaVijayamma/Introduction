package Exercis2;

public class FruitSalad {
    //Skapa tre olika Fruit ifrån main-metod i en annan klass FruitSalad
    public static void main(String[] args) {

        //Skapa ett objekt av klassen Fruit
        //datatyp variabelnamn = new konstruktor(parameter);
        //klassNamn variabelnamn = new klassNamn( värdet på parameter);
        Fruit apple = new Fruit("Red");
        Fruit orange = new Fruit("Orange");
        Fruit grapes = new Fruit("Purple");


        //Anropa denna metod för de tre frukterna i FruitSalad

      apple.printFruitColor();
      orange.printFruitColor();
      grapes.printFruitColor();
      /*  System.out.println(apple.getColor());
        System.out.println(orange.getColor());
        System.out.println(grapes.getColor());

       */

    }
}
