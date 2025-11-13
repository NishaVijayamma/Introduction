package Exercis2;


//Skapa en class Fruit som beskriver olika frukter
public class Fruit {
    //Sparar information
    //Attributet som definieras i konstruktorn heter color och är fruktens färg

    private String color ;

    // Definition of konstruktor
    // ge ursprungsvärde till våra attributet
    // public klassNamn (){
    //    color ="yellow";      }

    //Definition av en konstruktor med parameter
    //public KlassNamn(datatyp variabelnamn){}

    public Fruit (String fruitColor) {
        color = fruitColor;
    }

    //Utöka Fruit så att det kan skriva ut färgen på frukten
    public void printFruitColor() {
        System.out.println(" Colour of fruit is:"+color);;
    }
   /* public String getColor(){

   // göra andra saker
   // Beräkningar
   // Utskrifter
   // Loopar och if satsar  använder denna return method

        return color;
    }*/


}
