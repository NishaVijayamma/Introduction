package Fibnocci;

import java.util.HashMap;

public class FibnocciHashmap {
    public static int fibnocci(int n){
        HashMap<Integer,Integer> fibnocciMap =new HashMap<>();
        fibnocciMap.put(1,0);
        if (n>1)fibnocciMap.put(2,1);
        if (n>2){
            for (int i =3;i<=n;i++) {

                int num =fibnocciMap.get(i-1)+fibnocciMap.get(i-2);
                fibnocciMap.put(i,num);

            }
        }

        return fibnocciMap.get(n);

    }

}
