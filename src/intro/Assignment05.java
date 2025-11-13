package intro;
/*
Läs in ett heltal motsvarande svenska kronor och skriv ut motsvarande värde i pund
respektive dollar. Antag att kursen är : 1 dollar = 6 kr, 1 pund = 10 kr.
 */


public class Assignment05 {
    public static void main(String[] args) {

        //  Input  swedish krono
        float kronor = 100;
        //
        float dollar = kronor/6;
        System.out.println("Dollar correspond to kronor is:" + dollar);

        float pound = kronor/10;
        System.out.println("Pound corresponds to kronor is:" + pound);
    }
}
