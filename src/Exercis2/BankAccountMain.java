package Exercis2;

import java.util.Scanner;
public class BankAccountMain {
    public static void main(String[] args) {
        Scanner scan = new Scanner( System.in);
        // Create object for bankAccount
        BankAccount myAccount = new BankAccount();
        // call print balance  function in the  BankAccount class
        //myAccount.printBalance();
        System.out.println("How much amount do you want to deposit?");
        // call deposit function
        myAccount.deposit(scan.nextInt());
        //print new amount
        System.out.println("New balance is"+myAccount.getBalance());
        myAccount.deposit(scan.nextInt());
       // myAccount.printBalance();
        System.out.println("New balance is"+myAccount.getBalance());
        // Call withdrawal or amount removing function
        System.out.println(" How much amount do you want to withdraw?");
        myAccount.withdraw(scan.nextInt());



    }
}
