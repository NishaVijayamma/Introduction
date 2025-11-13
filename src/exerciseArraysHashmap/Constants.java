package exerciseArraysHashmap;

import java.util.ArrayList;
import java.util.HashMap;

public class Constants {
    public static void main(String[] args) {
        // array -snabb,primitive typer, statisk
        double[] constArr = {3.1415926535, 2.7182818284, 1.4142135623, 1.6180339887, 2.3025850929};
        System.out.println(constArr);
        for (int i =0;i < constArr.length;i++) System.out.println(constArr[i]);
        for(double c : constArr) System.out.println(c);
        //ArrayList   flexibel i slutet ,ej primitiva typer (använder klasser, tex Integer, String etc).svårare att hantera mittposterna
        //- lite långsammare
        ArrayList<Double> constArrList = new ArrayList<>();
        constArrList.add(3.1415926535);
        constArrList.add(2.7182818284);
        constArrList.add(1.4142135623);
        constArrList.add(1.6180339887);
        constArrList.add(2.3025850929);
        System.out.println(constArrList);
        for (int i = 0; i < constArrList.size(); i++) {
            System.out.println("ArrayList is "+constArrList.get(i));

        }
        // HashMap  bra på söka på en "nyckel",snabb, dict i python,
        HashMap< String,Double> constHashMap =new HashMap<>();
        constHashMap.put("pi",3.1415926535);
        constHashMap.put("e",2.7182818284);
        constHashMap.put("sqrt2",1.4142135623);
        constHashMap.put("phi",1.6180339887);
        constHashMap.put("ln10",2.3025850929);
        System.out.println(constHashMap);
        for (String key : constHashMap.keySet()) {
            System.out.println("HashMap "+ key + constHashMap.get(key));
        }
    }
}
