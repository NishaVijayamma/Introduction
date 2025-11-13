package zoo.mammals;

import zoo.animals.Animal;

public class dog extends Animal {
    public dog(String name, String food, String behaviour, String sound) {
        super(name, food, behaviour, sound);
    }


    @Override
    public String getName() {
        return super.getName();
    }

    public String getBehaviour() {
        return super.getBehaviour();
    }
}
