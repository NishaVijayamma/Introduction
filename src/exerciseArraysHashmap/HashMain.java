package exerciseArraysHashmap;

import java.util.HashMap;

public class HashMain {
    public static void main(String[] args) {
        //Spara namn, gatuadress och postnummer i en hashmap med namn som nyckel
        HashMap< String, HashMapAddress>nameAddr =new HashMap<>();
        nameAddr.put("Timmy",new HashMapAddress("luthagen",2137));
        nameAddr.put("Gimme", new HashMapAddress("Fyrishov",4564));
        nameAddr.put( "Kerstin", new HashMapAddress(" Gränby",5214));
        System.out.println(nameAddr.get("Timmy").getStreetAddress()+nameAddr.get("Timmy").getPostCode());
        System.out.println(nameAddr.get("Kerstin").getPostCode() +nameAddr.get("Kerstin").getStreetAddress());



    }
}
