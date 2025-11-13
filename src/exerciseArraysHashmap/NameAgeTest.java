package exerciseArraysHashmap;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
public class NameAgeTest {
    @Test
    void ageFirst(){
        assertEquals(60,NameAge.nameAgeHash("Lilly"));

    }
    @Test
    void ageSecond(){
        assertEquals(5,NameAge.nameAgeHash("Minnu"));

    }
    @Test
    void ageZero(){
        assertEquals(0,NameAge.nameAgeHash("olle"));

    }
}
