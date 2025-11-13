package exerciseFood;

public class Sausage extends Meal {

    public Sausage(){
        price =15;
    }

    public void serve(){
        System.out.println("  It is served  in a bun");
    }
    public void kindOfFood(){
        System.out.println();
        System.out.println("Sausage");
    }
    public void addKetchUp(){
        System.out.println("adding ketchup");
        price +=2;

    }

}
