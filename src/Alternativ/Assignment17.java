package Alternativ;
/*
Skapa ett program som läser in två tal och dividerar det första talet med det andra talet. Om
det andra talet (nämnaren) är 0 ska ett felmeddelande ges, annars ska kvoten skrivas ut.
 */

public class Assignment17 {
    public static void main(String[] args) {
        // First number / second number, if second number is 0 show an error message else quotient
        double first =9;
        double second =3;
        if(second!= 0){
            System.out.println( first/second);
        }
        else{
            System.out.println(" Error");
        }

    }

}
