package exercise4extraemail;

public class User {
    private String[] email;
    //count
    int i;

    public User(int size) {
        email = new String[size];
        this.i = 0;
    }

    public void addEmail(String emailNew) {
        if (i < email.length) {

            email[i] = emailNew;
            //increment the count
            i++;
        } else
        //If more than 4 emails ,then 4th email replace the first email

        {
            email[0] = emailNew;
        }

    }

    // To get the email at each positions of array
    public String getEmail(int index) {

        return email[index];
    }

    public boolean checkEmail(String emailNew) {
        boolean hasSpecialCharacter = false;
        boolean hasNoSameEmail = true;
        if (emailNew.contains("@")) {
            hasSpecialCharacter = true;

        }

        for (int j = 0; j < email.length; j++) {
            if (emailNew.equals(this.email[j])) {
                hasNoSameEmail = false;

            }
        }

        return hasSpecialCharacter && hasNoSameEmail;
    }

    public boolean removeEmail(String removeEmail) {
        boolean remove = false;
        for (int j = 0; j < email.length; j++) {

            if (removeEmail.equals(email[j])) {
                email[j]=" ";
                remove = true;
                // email[i]= emailNew;
            }
        }
        return remove;
    }

    public int countEmail() {
        return i;
    }
}
