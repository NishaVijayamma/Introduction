package exercise8example;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
public class Exercise8Example {
    @Test
    public void testSetName(){
        User user = new User("Nisha");

        user.setName("ThomasBetong");

       String  expected = "ThomasBetong";
       String actual = user.getName();
       assertEquals(expected, actual);
    }

}
