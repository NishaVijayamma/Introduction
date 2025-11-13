package exerciseArraysHashmap;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.*;

public class NameArrayTest {
    @Test
   public  void name() {
        NameArrayLogic myNames =new NameArrayLogic();
        myNames.addName("Pelle");

        assertEquals("Pelle", myNames.getName());

    }

    @Test
    public  void names() {
        NameArrayLogic myNames =new NameArrayLogic();
       myNames.addName("Pelle");
        myNames.addName("Olle");


        assertEquals("Pelle Olle", myNames.getName());

    }
    @Test
    public  void namesWithStop() {
        NameArrayLogic myNames =new NameArrayLogic();
        assertTrue(myNames.addName("Pelle"));
        assertTrue(myNames.addName("Olle"));
        assertTrue(myNames.addName("Nisse"));
        assertFalse(myNames.addName("stop"));
        assertEquals("Pelle Olle Nisse", myNames.getName());

    }
    @Test
    public  void namesRemoveFirst() {
        NameArrayLogic myNames =new NameArrayLogic();

        assertTrue(myNames.addName("Pelle"));
        assertTrue(myNames.addName("Olle"));
        assertTrue(myNames.addName("Nisse"));
        assertFalse(myNames.addName("stop"));
        myNames.renew(0, "Nilla");
        assertEquals("Nilla Olle Nisse", myNames.getName());



    }

    @Test
    public void namesReplaceFirstAndLast() {
        NameArrayLogic myNames =new NameArrayLogic();
        assertTrue(myNames.addName("Pelle"));
        assertTrue(myNames.addName("Olle"));
        assertTrue(myNames.addName("Nisse"));
        assertFalse(myNames.addName("stop"));
        myNames.replace(0, 2);
        assertEquals("Nisse Olle Pelle", myNames.getName());
    }


}
