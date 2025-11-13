package exercise4;

// Create class User
public class User {

    // Set attribute  for saving the parameters
    private String userName;
    private String password;
    private String typeOfUser;
    private int count;

    // Constructor
    public User(String userName, String password) {
        this.userName = userName;
        this.password = password;
        this.typeOfUser = "normal";
        this.count=0;
    }

    public String getUserName() {
        return userName;

    }

    public String getPassword() {
        return password;
    }

    public void setUserName(String userNameNew) {

        if (userNameNew.length() >= 4) {
            userName = userNameNew;
        } else {

            userName = userName;
        }
    }


    // code to update password, minimum 7 letters and maximum 20 letters
    public String setPassWord(String passwordNew) {

        if (passwordNew.length() >= 7 && passwordNew.length() <= 20) {

            return password = passwordNew;
        } else {

            return password;
        }
    }



    public String getTypeOfUser() {
        return typeOfUser;
    }


    // Change typeof user

    public void setTypeOfUser(String typeOfUser) {
        this.typeOfUser = typeOfUser;
    }




    public void setCorrectTypeOfUser(String newTypeUser) {

        if (newTypeUser.equals("normal") || newTypeUser.equals("admin") || newTypeUser.equals("super")) {
            typeOfUser = newTypeUser;
        }
        // count++;
       /* if (count>20){
            typeOfUser="gold member";
        }
        else {
            typeOfUser = newTypeUser;
        }
        */

    }


    public void setPassWordUpdate(String passwordNew) {

        for (int i = 0; i < passwordNew.length(); i++) {
            char c = passwordNew.charAt(i);
            if (!Character.isLetterOrDigit(c)) {
                password = passwordNew;
            } else {
                password = password;
            }
        }

    }

    public void setupperAndLowerCase(String passwordNew) {
        boolean hasUpperCase =false;
        boolean hasLowerCase =false;
        for (int i = 0; i < passwordNew.length(); i++) {
            char c = passwordNew.charAt(i);
            if (Character.isUpperCase(c)) {
                hasUpperCase = true;
            }
            if(Character.isLowerCase(c)) {
                hasLowerCase = true;
            }
            if(hasUpperCase && hasLowerCase){
                password=passwordNew;
            }

        }
    }

    // Set correct type of user
    public void correctTypeOfUser(String newTypeUser) {


    }
    public int getCount(){
        return count;
    }
}

