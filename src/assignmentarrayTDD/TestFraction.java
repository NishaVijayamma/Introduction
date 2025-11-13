package assignmentarrayTDD;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

public class TestFraction {
    @Test
    public void getNumerator(){
        // Arrange

        Fraction fraction = new Fraction(5,2);
        // Act

        int actual = fraction.getNumerator();
        int expected =5;
        //Assert
        assertEquals(expected, actual);

    }
    @Test
    public void getDenominator(){
        // Arrange

        Fraction fraction = new Fraction(5,2);
        // Act

        int actual = fraction.getDenominator();
        int expected =2;

        //Assert
        assertEquals(expected, actual);

    }


    @Test
    public void checkDenominatorEqualtoZero(){
        // Arrange

        Fraction fraction = new Fraction(5,0);
        // Act

        String actual = fraction.checkDenominator( );
        String expected ="Error";

        //Assert
        assertEquals(expected, actual);

    }

    @Test
    public void checkDenominatorNotEqualtoZero(){
        // Arrange

        Fraction fraction = new Fraction(5,1);
        // Act

        String actual = fraction.checkDenominator( );
        String expected ="5/1";

        //Assert
        assertEquals(expected, actual);

    }


}
