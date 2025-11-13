package exercise4;
// testing library

import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertEquals;

public class UserTest {
    @Test

    public void testCreateUser() {
        // arrange
        User user = new User("Nisha", "N123v");
        // expected result

        // Act
        // expected result
        String expectedUserName = "Nisha";
        //Actual
        String actualUserName = user.getUserName();

        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedUserName,actualUserName);

    }
    @Test

    public void testGetPassword() {
        // arrange
        User user = new User("Nisha", "N123v");

        // Act
        // expected result
        String expectedPassword = "N123v";
        //Actual
        String actualPassword = user.getPassword();
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedPassword,actualPassword);
    }
    @Test
    public void testChangeUserName() {
        // arrange
        User user = new User("Nisha", "N123v");
        // Act
        // expected result
        String expectedUserName = "Nishaaa";
        //Actual
        user.setUserName("Nishaaa");
        String actual = user.getUserName();
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedUserName, actual);
    }
    @Test
    public void testUserNameLessThan4Characters(){
        // arrange
        User user = new User ("Nisha", "N123v");
        // Act
        user.setUserName("Nis");
        String actual = user.getUserName();
        // expected result
        String expectedUserName ="Nisha";
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedUserName,actual);

    }

    @Test
    public void testUserNameGreaterThan4Characters() {
        // arrange
        User user = new User("Nisha", "N123v");
        // Act
        user.setUserName("NishaVija");
        String actual = user.getUserName();
        // expected result
        String expectedUserName = "NishaVija";
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedUserName, actual);

    }
    @Test
    public void testUserNameWith4Characters() {
        // arrange
        User user = new User("Nisha", "N123v");
        // Act
        user.setUserName("Nish");
        String actual = user.getUserName();
        // expected result
        String expectedUserName = "Nish";
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedUserName, actual);

    }
    @Test
    public void testUpdatePassWord () {
        // arrange
        User user = new User("Nisha", "N123v");

        // Act
        user.setPassWord("N1234595v");
        String actual = user.getPassword();
        // expected result
        String expectedPassWord ="N1234595v";
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedPassWord, actual);

    }

    @Test
    public void testUpdatePassWordLessThan7letters () {
        // arrange
        User user = new User("Nisha", "N123v");
        // expected result
        String expectedPassWord = "N123v";
        // Act

        String actual = user.setPassWord("N123");
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedPassWord, actual);

    }
    @Test
    public void testUpdatePassWordGreaterThan20letters () {
        // arrange
        User user = new User("Nisha", "N123v");
        // expected result
        String expectedPassWord = "N123v";
        // Act

        String actual = user.setPassWord("N12345678941vbnsfgh21");
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedPassWord, actual);

    }

    // Test to get attribute typeof user
    @Test
    public void testGetTypeOfUser () {
        // arrange
        User user = new User("Nisha", "N123v");
        // expected result
        String expectedTypeOfUser = "normal";
        // Act

        String actual = user.getTypeOfUser();
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedTypeOfUser, actual);

    }





   // test to change type of user
    @Test
    public void testChangeTypeOfUser () {
        // arrange
        User user = new User("Nisha", "N123v");
        // expected result
        String expectedTypeOfUser = "student";
        // Act
        user.setTypeOfUser("student");
        String actual = user.getTypeOfUser();
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedTypeOfUser, actual);

    }

    // Correct values for type of user

    @Test
    public void testCorrectTypeOfUser () {
        // arrange
        User user = new User("Nisha", "N123v");
        // expected result
        String expectedTypeOfUser = "normal";
        // Act
        user.setTypeOfUser("normal");
        String actual = user.getTypeOfUser();
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedTypeOfUser, actual);

    }

    @Test
    public void testUpdatePassWordWithSpecialCharacters () {
        // arrange
        User user = new User("Nisha", "N123v");

        // Act
        user.setPassWordUpdate("N1234#595v");
        String actual = user.getPassword();
        // expected result
        String expectedPassWord = "N1234#595v";
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedPassWord, actual);
    }
    @Test
    public void testUpdatePassWordWithNoSpecialCharacters () {
        // arrange
        User user = new User("Nisha", "N123v");

        // Act
        user.setPassWordUpdate("N1234595V");
        String actual = user.getPassword();
        // expected result
        String expectedPassWord = "N123v";
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedPassWord, actual);
    }
    @Test
    public void testPassWordHasUpperCaseAndLowerCaseAlphabets () {
        // arrange
        User user = new User("Nisha", "N123v");

        // Act
        user.setupperAndLowerCase("N1234595v");
        String actual = user.getPassword();
        // expected result
        String expectedPassWord = "N1234595v";
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedPassWord, actual);
    }

   /* // type of user can be a "goldmember"
    @Test
    public void testtypeOfUserAsGoldMember() {
        // arrange
        User user = new User("Nisha", "N123v");

        // Act

        for (int i=0; i<25;i++){
            user.setCorrectTypeOfUser("super");
        }
        String actual = user.getTypeOfUser();
        // expected result
        String expectedPassWord = "gold member";
        // assert
        // Checking the expected and actual result are equal
        assertEquals(expectedPassWord, actual);

    }*/
}
