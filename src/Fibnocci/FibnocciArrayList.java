package Fibnocci;

import java.util.ArrayList;

public class FibnocciArrayList {
    public static int fibnocciArrList(int n) {
        ArrayList<Integer>fibArrList = new ArrayList<>();
        fibArrList.add(0);
        if (n>1)fibArrList.add(1);
        if (n>2) {
            for (int i = 3; i <= n; i++) {
                int input =fibArrList.get(i-2)+fibArrList.get(i-3);
                fibArrList.add(input);
            }
        }
        return fibArrList.get(n-1);

    }
}
