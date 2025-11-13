package exerciseInheritance;

public class ConversionLogic {
    //attributes
    private int data;
    private char result;
    private char[] alphabet ;
    // constructor
    public ConversionLogic( ){
        this.data = data;
        this.result =' ';
        alphabet =new char[26];
    }

    public void setData(int number) {
        data = number;
    }

    public char getData() {
        for (int i = 0; i < 26; i++) {
            // ASCII A =65
            alphabet[i] = (char) ('A' + i);
        }
        result = alphabet[data -1];
        return result;
    }
}
