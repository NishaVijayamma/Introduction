package exercise3;

// Create a class Dog
public class Dog {
    //Set  attribute
    private String name;
    private String breed;
    // Add an attribute to dog's age
    private int age ;

    // Create constructor
    public Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
        this.age =0;
    }
    // Create a method bark to print "Woff!"
    public void bark(){
        System.out.println("Woff!");
    }
    // Create a method dog is 1 year old
    public void setAgeOne(){
        age+=1;
        System.out.println( age);
    }
    // Create a method to update dog's age
    public void setDogsAge(int dogsAge){
        this.age=dogsAge;
        System.out.println( name+ " is "+age +"year's old");
    }
    // Create a method getHumanAge to return dog's age converted to humansage
    public int getHumanAge(){
        return 7*age;

    }
    // Create a method to return name
    public String getName(){
        return name;
    }

    //    //Skapa en metod som ändrar name till ett smeknamn på hunden
    //    genom att lägga till "-hundis" på slutet av name
    // change name
    public String changeName(String lastName){
        name = name+lastName;
        return name;
    }


}
