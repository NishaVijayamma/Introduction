package exercise3;

public class DogMain {
    public static void main(String[] args) {
        // Create dog object
        Dog myDog = new Dog("Goldy", "Pug");
        // call the method bark to print woff
        myDog.bark();
        // method for dog is one year old
        myDog.setAgeOne();
        // updating dog's age
        myDog.setDogsAge(5);
        // print human age
        System.out.println("Humans age ="+myDog.getHumanAge());
        // print Dog's name
        System.out.println(myDog.getName());
        // print change name
        System.out.println(myDog.changeName("-dogis"));
    }
}
