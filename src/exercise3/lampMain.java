package exercise3;

public class lampMain {
    public static void main(String[] args) {
        // create object for class lamp
        Lamp mylamp = new Lamp(false);
        // Toggle the lamp between on and off
        mylamp.turnOn();
        mylamp.turnOff();
        mylamp.turnOn();
        mylamp.turnOff();
    }
}
