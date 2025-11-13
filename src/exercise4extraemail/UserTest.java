package exercise4extraemail;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
public class UserTest {
    @Test
    public void setEmail() {
        // Arrange
        User user = new User(4);

        // Act

        user.addEmail("nana@gmail.com");
        user.addEmail("lana@gmail.com");
        user.addEmail("mina@gmail.com");
        user.addEmail("Neenu@gmail.com");

        String actual1 = user.getEmail(0);
        String actual2 = user.getEmail(1);
        String actual3 = user.getEmail(2);
        String actual4 = user.getEmail(3);

        //Assert
        assertEquals("nana@gmail.com", actual1);
        assertEquals("lana@gmail.com", actual2);
        assertEquals("mina@gmail.com", actual3);
        assertEquals("Neenu@gmail.com", actual4);

    }

    @Test
    public void testMoreThanFourEmail() {
        // Arrange
        User user = new User(4);

        // Act

        user.addEmail("nana@gmail.com");
        user.addEmail("lana@gmail.com");
        user.addEmail("mina@gmail.com");
        user.addEmail("Neenu@gmail.com");
        user.addEmail("Lilly123@gmail.com");

        String actual1 = user.getEmail(0);


        //Assert
        //Replaced the first email with the 4 th one
        assertEquals("Lilly123@gmail.com", actual1);

    }

    @Test
    public void testEmailHasSpecialCharacter() {
        // Arrange
        User user = new User(4);

        // Act

        boolean actual1 = user.checkEmail("nana@gmail.com");

        //Assert

        assertEquals(true, actual1);

    }

    @Test
    public void testEmailHasNoSpecialCharacter() {
        // Arrange
        User user = new User(4);


        boolean actual1 = user.checkEmail("nanagmailcom");

        //Assert

        assertEquals(false, actual1);

    }

    @Test
    public void testEmailHasNoSameEmail() {
        // Arrange
        User user = new User(4);

        user.addEmail("nana@gmail.com");
        user.addEmail("lana@gmail.com");
        user.addEmail("mina@gmail.com");
        user.addEmail("Neenu@gmail.com");

        boolean actual1 = user.checkEmail("nanaa@gmail.com");

        //Assert

        assertEquals(true, actual1);

    }

    @Test
    public void testEmailHasSameEmail() {
        // Arrange
        User user = new User(4);

        user.addEmail("nana@gmail.com");
        user.addEmail("lana@gmail.com");
        user.addEmail("mina@gmail.com");
        user.addEmail("Neenu@gmail.com");
        boolean actual1 = user.checkEmail("nana@gmail.com");

        //Assert

        assertEquals(false, actual1);

    }

    @Test
    public void testRemoveEmail() {
        // Arrange
        User user = new User(4);

        user.addEmail("nana@gmail.com");
        user.addEmail("lana@gmail.com");
        user.addEmail("mina@gmail.com");
        user.addEmail("Neenu@gmail.com");
        boolean actual1 = user.removeEmail("nana@gmail.com");

        //Assert

        assertEquals(true, actual1);

    }

    @Test
    public void testCountEmail() {
        // Arrange
        User user = new User(4);

        user.addEmail("nana@gmail.com");
        user.addEmail("lana@gmail.com");
        user.addEmail("mina@gmail.com");
        user.addEmail("Neenu@gmail.com");
        int actual = user.countEmail();

        //Assert

        assertEquals(4, actual);

    }
}
