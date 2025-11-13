package exerciseArraysHashmap;

import java.util.ArrayList;

public class NameArrayLogic {
    // attribute
    private ArrayList< String>namesArrList =new ArrayList<>();

public boolean addName (String name){
    if (!name.equals("stop")) {
        namesArrList.add(name);
        return true;
    }
    return false;
}
    public String getName(){
        String  names =" ";
        for(String name :namesArrList){
            names =names.concat(name).concat(" ");
        }
        return names.trim();

    }
    public void renew(int index,String name){
    namesArrList.set(index,name);
    }
    public void replace (int indexA,int indexB){
    String tempNameA = namesArrList.get(indexA);
    namesArrList.set(indexA,namesArrList.get(indexB));
    namesArrList.set(indexB,tempNameA);
    }

  /*  public void addName(String input) {

        ArrayList<String> names = new ArrayList<>();
        //Avsluta sparandet när man skriver stop
        while (!isStop) {

            if (input.equals("stop")) {
                isStop = true;

            } else {
                // Spara namn som man läser in

                names.add(input);
                isStop = false;
            }
        }
        //Skriva ut alla namnen som har sparats
        // System.out.println(names);
        for (int i = 0; i < names.size(); i++) {
            //Skriva över med ett nytt namn på första platsen i ArrayList
            names.set(0, "Ninu");
            // System.out.println(names.get(i));
            //Byta plats på första och sista namnet
            String first = names.get(0);// Spara första namn i "first"
            String last = names.get(names.size() - 1); // Spara Sista namn i "last " variable
            names.set(0, last); // byta namn i första plats
            names.set(names.size() - 1, first);
            System.out.println(names.get(i));

        }
    }*/
}
