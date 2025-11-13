package assignmentarray;

public class Assignment66 {
    //I en array finns ett personnummer. Skapa ett program som kontrollerar att födelsedatum och
    //de fyra sista siffrorna åtskiljs av ett bindestreck. Skriv ut ett felmeddelande om så ej är fallet.
    public static void main(String[] args) {
        // array with one personel number
        String[] personelNumber = {"19770025-1111"};

        String number = personelNumber[0];
        // check if there is any hypen in the personel number
        if (number.charAt(8) != '-') {
            System.out.println("not correct");
        }
        else
        {
            System.out.println("correct");
        }
    }


}

