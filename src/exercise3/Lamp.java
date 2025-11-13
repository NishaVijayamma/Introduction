package exercise3;
//Create a class Lamp

public class Lamp {
    // Attribute
    private boolean on;

    // constructor
    public Lamp(boolean on) {
        this.on = on;
    }

    // Create method for turnOn
    public void turnOn() {

        on = true;
        System.out.println(" Lamp is now on");
    }

    // Create a method to turnOff
    public void turnOff() {
        on = false;
        System.out.println(" Lamp is now off");
    }


}
