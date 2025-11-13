package Fibnocci;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
public class FibnocciHashMapTest {
    @Test
    void fibnocci1() {
        assertEquals(0, FibnocciHashmap.fibnocci(1));

    }
    @Test
    void fibnocci2() {
        assertEquals(1, FibnocciHashmap.fibnocci(2));

    }

    @Test
    void fibnocci3() {
        assertEquals(1, FibnocciHashmap.fibnocci(3));

    }

    @Test
    void fibnocci4() {
        assertEquals(2, FibnocciHashmap.fibnocci(4));

    }

    @Test
    void fibnocc10() {
        assertEquals(34, FibnocciHashmap.fibnocci(10));

    }
}
