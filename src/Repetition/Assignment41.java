package Repetition;
/*
Skapa ett program som skriver ut summan av talen 1 till 50
 */

public class Assignment41 {
    public static void main(String[] args) {
        // sum of the numbers 1 to 50
        // Save the sum in the variable sum
        int sum =0;
       // Loop starts with 1 and ends  with 50
        for (int i =1; i<=50 ;i++){
            sum =sum+i;
        }
        //print sum
        System.out.println(" Sum of the numbers 1 to 50 is "+ " " +sum);
    }
}
