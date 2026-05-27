
package chatapp;

import java.util.regex.Pattern;

public class Login {

    boolean loginUser(User registeredUser, String loginUser, String loginPass) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    boolean returnLoginStatus(boolean loginSuccess, User registeredUser) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


    private static final int MAX_USERNAME_LEN = 5;
    private static final int MIN_PASSWORD_LEN = 8;
    private static final String SA_PHONE_REGEX = "^\\+27[0-9]{9}";

    public boolean checkUserName(String username) {
        if (username == null) return false;
        return username.contains("_")
                && username.length() <= MAX_USERNAME_LEN
                &&!username.startsWith("_")
                &&!username.endsWith("_");
    }

    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < MIN_PASSWORD_LEN) return false;

        boolean hasUpper = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasNumber = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasUpper && hasNumber && hasSpecial;
    }

    public boolean checkCellPhoneNumber(String phone) {
        if (phone == null) return false;
        return Pattern.matches(SA_PHONE_REGEX, phone);
    }

    public String registerUser(String username, String password, String phone) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber(phone)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        return "User registered successfully.";
    }

    public boolean loginUser(User registeredUser, String inputUser, String inputPass) {
        return registeredUser!= null
                && registeredUser.getUsername().equals(inputUser)
                && registeredUser.getPassword().equals(inputPass);
    }

}   

