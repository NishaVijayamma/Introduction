package exerciseInheritance;

public class Frog extends Animal{
    // attribute
    private int numberOfJumps;
    //private String name;
    //private int age;


    // Constructor
    public Frog(String name, int age, int numberOFJumps) {
        super (name,age);
        this.numberOfJumps =numberOFJumps;
    }


    public void getFood(){
        System.out.println("eats files");
    }
  /*  public void print(){
        this.getFood();
        super.getFood();
    }*/
    public void behaviour(int length){
        System.out.println( "Jumps" + " "+numberOfJumps+ " times and length is"+ length +"m");
    }


}

    /*// method to print animals name
    public void getName() {

    }
    public void getAge(){

    }*/

// method to print behaviour
   /* public void getBehaviour( int length, int numberOfJumps) {
        int totalDistance = length * numberOfJumps;
        System.out.println( name + " "+  " likes jumping and it jumps" + " "+numberOfJumps +" times" +
                " and the length is" + " " + length + "cm/jump " +" total distance covered is "+ totalDistance);

    }*/
