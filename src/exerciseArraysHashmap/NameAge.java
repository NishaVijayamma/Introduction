package exerciseArraysHashmap;

import java.util.HashMap;

public class NameAge {
    public static int nameAgeHash(String name){
        HashMap< String,Integer>nameAgeHM =new HashMap<>();
        nameAgeHM.put("Lilly",60);
        nameAgeHM.put("Minnu",5);
        // nameAgeHM.get("Lilly");
        if (nameAgeHM.containsKey(name)){
            return nameAgeHM.get(name);
        }
        else return 0;


    }
}
