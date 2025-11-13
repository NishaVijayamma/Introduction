package exerciseInheritance;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

public class NumberTest {
    @Test
    public void testFirstAlphabet() {
        // arrange
        ConversionLogic conversion = new ConversionLogic();
        // act
        conversion.setData(1);
        char actual = conversion.getData();
        char expected = 'A';
        // Assert

        assertEquals(expected, actual);
    }

    @Test
    public void testCAlphabet() {
        // arrange
        ConversionLogic conversion = new ConversionLogic();
        // act
        conversion.setData(3);
        char actual = conversion.getData();
        char expected = 'C';
        // Assert

        assertEquals(expected, actual);
    }
    @Test
    public void testZAlphabet() {
        // arrange
        ConversionLogic conversion = new ConversionLogic();
        // act
        conversion.setData(26);
        char actual = conversion.getData();
        char expected = 'Z';
        // Assert

        assertEquals(expected, actual);
    }
}
