package intro;
/*
Skapa ett program som beräknar och skriver ut arean och omkretsen av en rektangel.
Rektangelns sidor ska läsas in.
 */
import java.util.Scanner; // import scanner class to get the user input
public class Assignment8 {
    // Calculate and prints the area and perimeter of a rectangle
    // Area = length * width
    // Perimeter = 2(length + width)
    public static void main(String[] args) {
        // create a scanner object scan to enter the length
        Scanner scanLen = new Scanner(System.in);
        System.out.println(" Enter the value of length: ");
        // read the value of length
        double length = scanLen.nextDouble();

        // create a scanner object scan to enter the width
        Scanner scanWid = new Scanner(System.in);
        System.out.println(" Enter the value of length: ");
        // read the value of length
        double width = scanWid.nextDouble();

        double area = length* width;
        double perimeter = 2*(length + width);
        System.out.println(" Area of a rectangle is:" + area);
        System.out.println(" Perimeter of a rectangle is:" + perimeter);



    }
}
