package hashmapTest;

import java.util.HashMap;

public class NameAge {
    private HashMap< String,Integer> nameAges=new HashMap<>();

    public void addPerson(String name, int i) {
        nameAges.put(name, i);
    }

    public int getAge(String name) {
        if (nameAges.containsKey(name)) {
            return nameAges.get(name);
        }
        return 0;
    }
}
