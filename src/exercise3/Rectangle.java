package exercise3;
// Create a class rectangle

public class Rectangle {
    // Set attribute for breadth and height
    private int breadth;
    private int height;

    // Constructor  for the above attributes
    public Rectangle(int breadth, int height)
    {
        this.breadth = breadth;
        this.height = height;
    }
    // Method to return rectangles area
    public int calculateArea() {
        return breadth * height;
    }
    // Method to return rectangles perimeter
    public int calculatePerimeter()
    {
        return 2 * (breadth + height);
    }

    //Utöka Rectangle: Lägg till en metod isSquare som returnerar om rektangeln är en kvadrat
    // Method to check  whether the rectangle is a square
    public boolean isSquare() {

      /*  boolean isSquare =false;
        if ( breadth == height){
            isSquare= true;
        }
        return isSquare;*/
        if ( breadth == height){
            return true;
        }
        else
            return false;
    }


}
