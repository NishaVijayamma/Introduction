package exercise3;
// Create main method for class Item
public class itemMain {
    public static void main(String[] args) {
        // Create object for class item
        Item myDiscount = new Item("Bag",200);
        // Print the new price after discount
        // discount is 20%
        System.out.println("New price for the item "+ " "+ myDiscount.getName()+" ="+ myDiscount.applyDiscount(0.2));
    }

}
