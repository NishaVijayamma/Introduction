package exerciseInheritance;
// huvud or superclass
public class Animal {

    private String name;
    private int age;
    // constructor super class
    public Animal( String name, int age){
        this.name = name;
        this.age = age;
    }
    protected void getName(){
        System.out.println("Name is"+this.name);
    }
    protected void getAge(){
        System.out.println("Age is " +this.age);
    }

    protected void getFood() {
        System.out.println("Eating grass");
    }
   protected void behaviour(){
        System.out.println("sleeping");
    }
}
