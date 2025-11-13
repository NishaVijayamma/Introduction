package assignmentarray;

public class Assignment67 {
    public static void main(String[] args) {
        //.Om den näst sista siffran är jämn i personnumret är det en kvinna, om den är ojämn är det
        //en man. Avgör om personen i föregående uppgift är man eller kvinna.

        String[] personelNumber = {"1","9","7","7","0","2","2","5","-","1","1","1","1"};

        if (Integer.parseInt(personelNumber[11]) %2!= 0) {
            System.out.println("Men");
        } else {
            System.out.println("Women");
        }
    }

    }

