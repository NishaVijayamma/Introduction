package exerciseInheritance;

public class Bicycle extends Vehicle{
    private  int newGear;
    // number of gears
    public void nbrOfGears(int nbr){
        gears += nbr;
        System.out.println("Total gears" +gears);

    }
    // select gear
    public void selectGear( int gear){
        if ( gear >0 && gear < gears){
          newGear = gear;
        }

    }
    public void increaseSpeed(int force){
        speed+= force*newGear;
    }

}
