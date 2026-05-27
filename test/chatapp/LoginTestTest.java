

package chatapp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTestTest {



    Login login = new Login();

    // --- Username Tests ---
    @Test
    public void testUsernameCorrectlyFormatted() {
        assertTrue(login.checkUserName("tee_2"));
    }

    @Test
    public void testUsernameTooLong() {
        assertFalse(login.checkUserName("teen_2"));
    }

    @Test
    public void testUsernameNoUnderscore() {
        assertFalse(login.checkUserName("teen1"));
    }

    @Test
    public void testUsernameStartsWithUnderscore() {
        assertFalse(login.checkUserName("_tee"));
    }

    @Test
    public void testUsernameEndsWithUnderscore() {
        assertFalse(login.checkUserName("te_"));
    }

    @Test
    public void testUsernameNull() {
        assertFalse(login.checkUserName(null));
    }

    // --- Password Tests ---
    @Test
    public void testPasswordMeetsComplexity() {
        assertTrue(login.checkPasswordComplexity("Lathitha22#"));
    }

    @Test
    public void testPasswordTooShort() {
        assertFalse(login.checkPasswordComplexity("Lathi1!"));
    }

    @Test
    public void testPasswordNoUppercase() {
        assertFalse(login.checkPasswordComplexity("lathitha1!"));
    }

    @Test
    public void testPasswordNoNumber() {
        assertFalse(login.checkPasswordComplexity("Lathitha!"));
    }

    @Test
    public void testPasswordNoSpecialChar() {
        assertFalse(login.checkPasswordComplexity("Lathitha1"));
    }

    @Test
    public void testPasswordNull() {
        assertFalse(login.checkPasswordComplexity(null));
    }

    // --- Cell Number Tests ---
    @Test
    public void testCellNumberCorrectlyFormatted() {
        assertTrue(login.checkCellPhoneNumber("+27789707003"));
    }

    @Test
    public void testCellNumberIncorrectlyFormatted() {
        assertFalse(login.checkCellPhoneNumber("07897666"));
    }

    @Test
    public void testCellNumberWrongLength() {
        assertFalse(login.checkCellPhoneNumber("+277897070032"));
    }

    @Test
    public void testCellNumberNull() {
        assertFalse(login.checkCellPhoneNumber(null));
    }

    // --- Registration Messages ---
    @Test
    public void testRegisterUserInvalidUsername() {
        String result = login.registerUser("thanti!!!!!!!!", "Lathitha22#", "+27789707003");
        assertEquals("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.", result);
    }

    @Test
    public void testRegisterUserInvalidPassword() {
        String result = login.registerUser("tee_2", "lathitha", "+27780707003");
        assertEquals("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.", result);
    }

    @Test
    public void testRegisterUserInvalidCell() {
        String result = login.registerUser("tee_2", "Ch&&sec@ke99!", "08966553");
        assertEquals("Cell phone number incorrectly formatted or does not contain international code.", result);
    }

    @Test
    public void testRegisterUserSuccess() {
        String result = login.registerUser("tee_2", "Lathitha22#", "+27780707003");
        assertEquals("User registered successfully.", result);
    }

    // --- Login Tests ---
    @Test
    public void testLoginSuccessful() {
        User u = new User("tee_2", "Lathitha22#", "+27789797003", "Thanti", "Penxa");
        assertTrue(login.loginUser(u, "tee_2", "Lathitha22#"));
        assertEquals("Welcome Thanti Penxa it is great to see you.", login.returnLoginStatus(true, u));
    }

    @Test
    public void testLoginFailedWrongUsername() {
        User u = new User("tee_2", "Lathitha22#", "+27789707003", "Thanti", "Penxa");
        assertFalse(login.loginUser(u, "wrongUser", "Lathitha2#"));
        assertEquals("Username or password incorrect, please try again.", login.returnLoginStatus(false, u));
    }

    @Test
    public void testLoginFailedWrongPassword() {
        User u = new User("tee_2", "Lathitha22#", "+27789707003", "Thanti", "Penxa");
        assertFalse(login.loginUser(u, "tee_2", "wrongPass"));
        assertEquals("Username or password incorrect, please try again.", login.returnLoginStatus(false, u));
    }

    @Test
    public void testLoginFailedNullUser() {
        assertFalse(login.loginUser(null, "tee_2", "Lathitha22#"));
    }
}   
    