package zoo.animals;

public class Animal {
    /*
    public class Animal {
    //Attribut
    // Namn, mat, beteende, ljud
}
 */
    // Attribut
    public String name;
    public String food;
    public String behaviour;
    public String sound;

    public Animal(String name, String food,String behaviour,String sound) {
        this.name =name;
        this.food =food;
        this.behaviour=behaviour;
        this.sound=sound;

    }


    protected String getName(){
        return name;
    }
    protected String getFood(){
        return food;
    }
    protected String getBehaviour(){
        return behaviour;
    }
    protected  String getSound(){
        return sound;
    }


}
