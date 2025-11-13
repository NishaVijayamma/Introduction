package intro;
/*
Skapa ett program där en cirkels radie läses in. Cirkelns diameter, omkrets och area
skall beräknas och skrivas ut. (pi = 3.14).
 */
import java.util.Scanner; // import scanner class to get the user input
public class Assignment9 {
    // calculate diameter, circumference, and area of the circle.
    // diameter = 2* radius. circumference = 2*pi*r. area = pi* r**2, pi =3.14
    public static void main(String[] args) {
         // create a scanner object scan to enter the radius
        Scanner scan = new Scanner(System.in);
        System.out.println(" Enter the value of radius:");

        // Read the value of radius
        double radius = scan.nextDouble();

        // diameter
        double diameter = 2 * radius;
        // Circumference
        double circum = 2*3.14*radius;
        // Area
        double area = 2* 3.14* radius* radius;

        System.out.println(" Diameter of a circle is :" + diameter);
        System.out.println(" Circumference of a circle is :" + circum);
        System.out.println(" Area of a circle is :" + area);

    }
}
