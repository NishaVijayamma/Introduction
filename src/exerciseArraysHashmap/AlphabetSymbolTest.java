package exerciseArraysHashmap;
import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertEquals;

public class AlphabetSymbolTest {

@Test
    public void alphabetA(){
   // AlphabetSymbol logic =new  AlphabetSymbol ();

    assertEquals("!" ,AlphabetSymbol.getSymbols("A"));

    }

    @Test
    public void alphabetABC(){
        // AlphabetSymbol logic =new  AlphabetSymbol ();

        assertEquals("!?+" ,AlphabetSymbol.getSymbols("ABC"));

    }
    @Test
    public void decrypt(){
        // AlphabetSymbol logic =new  AlphabetSymbol ();

        assertEquals("YUR" ,AlphabetSymbol.decrypt(";~}"));

    }
    @Test
    public void testWithSpace(){
        // AlphabetSymbol logic =new  AlphabetSymbol ();

        assertEquals(";~} ;~}" ,AlphabetSymbol.getSymbols("YUR YUR"));

    }

}
