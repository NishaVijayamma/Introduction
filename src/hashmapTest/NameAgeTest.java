package hashmapTest;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
public class NameAgeTest {
    @Test
    public  void nameAge(){
        NameAge nameAge = new NameAge();
        nameAge.addPerson ("Pelle" ,15);
        assertEquals(15,nameAge.getAge("Pelle"));


    }
    @Test
    public  void namesAge(){
        NameAge nameAge = new NameAge();
        nameAge.addPerson ("Pelle" ,15);
        nameAge.addPerson ("Olle" ,45);
        nameAge.addPerson ("Kalle" ,25);
        assertEquals(45,nameAge.getAge("Olle"));


    }

    @Test
    public  void invalidName (){
        NameAge nameAge = new NameAge();
        nameAge.addPerson ("Pelle" ,15);
        nameAge.addPerson ("Olle" ,45);
        nameAge.addPerson ("Kalle" ,25);
        assertEquals(0,nameAge.getAge("Nisha"));


    }

}
