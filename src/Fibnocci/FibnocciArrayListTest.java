package Fibnocci;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
public class FibnocciArrayListTest {
    @Test
    // 0 1 1 2 3 8 13 21 34
    // N = (N-2) + (N-1)

    void fibnocci1() {
        assertEquals(0, FibnocciArrayList.fibnocciArrList(1));

    }

    @Test
    void fibnocci2() {
        assertEquals(1, FibnocciArrayList.fibnocciArrList(2));

    }

    @Test
    void fibnocci3() {
        assertEquals(1, FibnocciArrayList.fibnocciArrList(3));

    }

    @Test
    void fibnocci4() {
        assertEquals(2, FibnocciArrayList.fibnocciArrList(4));

    }

    @Test
    void fibnocc10() {
        assertEquals(34, FibnocciArrayList.fibnocciArrList(10));

    }



}
