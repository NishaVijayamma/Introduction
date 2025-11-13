package intro;
/*
Skapa ett program som beräknar vad du ska betala för en tank bensin. Indata är antal
liter, pris per liter och eventuell rabatt i procent. Utdata är priset som du ska betala
 */
public class Assignment7 {
    public static void main(String[] args) {
        // program to pay for en tank bensin
        double numOfLitres = 3;
        double pricePerLitres = 20;
        double discount =0.2;  // discount is 2%
        // calculate discounted price
        double discountPrice = pricePerLitres * 0.2;
        // Total price after discount
        double finalPrice = pricePerLitres - discountPrice;

        System.out.println(" Price to pay for bensin is : " + finalPrice);
    }
}
