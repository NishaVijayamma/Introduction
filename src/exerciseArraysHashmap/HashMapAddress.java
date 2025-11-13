package exerciseArraysHashmap;

public class HashMapAddress {
    // Attribute
    private String streetAddress;
    private int postCode;
    //constructor
    public HashMapAddress(String address,int postCode ){
        this.streetAddress=address;
        this.postCode =postCode;
    }
    // method to return address and post code
    public String getStreetAddress() {
        return streetAddress;
    }
    public int getPostCode() {
        return postCode;

    }

}
