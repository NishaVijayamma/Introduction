package exerciseInheritance;

public class Dog extends Animal {
    // Attribute
    private final String breed;


    // Constructor
    public Dog(String name,int age, String breed) {
        super(name,age);
        this.breed = breed;

    }

    // method to print animals name

    // method to print the behaviour
    public void behaviour(){
        System.out.println(" likes bark");
    }
    public void getFood(){
        System.out.println( "eats chicken");
    }

}
