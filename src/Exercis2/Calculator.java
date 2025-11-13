package Exercis2;

public class Calculator {
    // set the attribute
    private int num1;
    private int num2;

    // Constructor for the above numbers
    public Calculator (int first, int second){
        // this.num1 =first;
        num1 = first;
        num2 =second;
    }

    public int getsum( ){
    return num1 + num2;

    }
    public int getsub(){
    return num1 - num2;
    }

    public int getmul( ){
    return num1 *num2;
    }

     public int getdiv( ){

    return num1 / num2;
    }








}
