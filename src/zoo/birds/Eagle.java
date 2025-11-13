package zoo.birds;

import zoo.animals.Animal;

public class Eagle extends Animal {
    public Eagle(String name, String food, String behaviour, String sound) {
        super(name, food, behaviour, sound);
    }

    public String getName(){

     return super.getName();
    }
  public String getFood(){
        return super.getFood();
    }
}
