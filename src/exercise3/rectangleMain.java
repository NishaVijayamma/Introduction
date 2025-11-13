package exercise3;
// Main  method for class rectangle to print area and perimeter
public class rectangleMain {
    public static void main(String[] args) {
        // Create an object for class rectangle
        Rectangle myRectangle = new Rectangle(4, 5);
       // Rectangle rectangle2 = new Rectangle(5,5);
        // Call method calculateArea  and print rectangles area
        System.out.println("Area of a rectangle ="+ myRectangle.calculateArea());
        // Call method calculatePerimeter  and print rectangles perimeter
        System.out.println("perimeter of a rectangle ="+myRectangle.calculatePerimeter());
        // Call method isSquare to return the value of boolean  isSquare function
        if ( myRectangle.isSquare()){
            System.out.println("Rectangle are en square");
        }
        else {
            System.out.println("It is a rectangle");
        }

       // System.out.println("Is Rectangle  a square?  ="+ myRectangle.isSquare());
       // System.out.println(" Is Rectangle  a square? ="+ rectangle2.isSquare());


    }






}
