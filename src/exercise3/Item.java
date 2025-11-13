package exercise3;
// Create a class item
public class Item {
    // attribute for name and price
    private String name;
    private int price;
    // Constructor for item name and price
    public Item(String name, int price )
    {
        this.name =name;
        this.price = price;
    }
    // Method for Discount
    public Double applyDiscount( double discount){

        return price -price*discount;
    }
    // method to return name
    public String getName(){
        return name;
    }


}
