package Alternativ;
/*
En firma erbjuder sina kunder 10 procents rabatt om man vid ett inköpstillfälle handlar för
minst 1000 kr. Antag för enkelhetens skull att man bara handlar varor av ett visst slag. Skapa ett program som beräknar vad en kund ska betala. Indata till algoritmen ska vara antalet
köpta enheter och priset per enhet.
 */


public class Assignment16 {
    public static void main(String[] args) {
        double discountPercent =0.1;
        double noOfItems =2;
        double priceitem1 =600;
        double totalAmount = noOfItems *priceitem1;
        if ( totalAmount >= 1000){
            double discountAmount = totalAmount *discountPercent;
            totalAmount = totalAmount -discountAmount;
            System.out.println(totalAmount);
            
        }


    }
}
