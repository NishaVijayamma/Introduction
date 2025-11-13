package Fibnocci;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FibnocciTest {
    // 0 1 1 2 3 8 13 21 34
    // N = (N-2) + (N-1)
    @Test
    void fibnocci1() {
        assertEquals(0, Fibnocci.fibnocci(1));

    }

    @Test
    void fibnocci2() {
        assertEquals(1, Fibnocci.fibnocci(2));

    }

    @Test
    void fibnocci3() {
        assertEquals(1, Fibnocci.fibnocci(3));

    }

    @Test
    void fibnocci4() {
        assertEquals(2, Fibnocci.fibnocci(4));

    }

    @Test
    void fibnocc10() {
        assertEquals(34, Fibnocci.fibnocci(10));

    }
    @Test
   public  void testfibnocci() {
        assertThrows(NegativeArraySizeException.class, ()->{ Fibnocci.fibnocci(-1);
        });

    }

}
