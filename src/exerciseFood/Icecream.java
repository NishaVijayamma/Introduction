package exerciseFood;

public class Icecream extends Meal {

    public Icecream(){
        price =20;
    }
    public void serve(){
        System.out.println("  it is served in a cup");
    }
    public void kindOfFood(){
        System.out.println();
        System.out.println("Ice cream");
    }

    public void addSprinkles(){
        System.out.println("Adding sprinkles");
        price +=5;
    }

}
