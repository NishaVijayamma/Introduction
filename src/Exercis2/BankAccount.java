package Exercis2;
/*
Skapa ett program BankAccount som kan hålla 	koll på hur stort saldo man har (pengar på sitt 	konto)
 */
public class BankAccount {
    //set attribute
    private int balance;
    // Construtor
    public BankAccount(){
       this.balance =0;
    }
    //Utöka programmet så att man kan skriva ut 	saldot
    public void printBalance() {
        System.out.println("Account balance is ="  + balance);
    }
    //Utöka programmet så att man kan lägga till och ta bort en viss summa ifrån saldot
    // add new amount  to the existing balance
    public void deposit(int newAmount) {
        balance += newAmount;
    }
    // Withdraw some amount from the existing balance in the account
    public void withdraw(int withdrawAmount) {
        if (balance >= withdrawAmount) {
            balance = balance - withdrawAmount;
            printBalance();
        }
        else
        {
            System.out.println(" You have not enough money on your account");
      }

    }
     /*
Utöka programmet så att man i programmet
som anropar BankAccount får reda på vad
saldot är (så att man kan skriva ut det ifrån
main-programmet istället för direkt i 	BankAccount)
 */

     public int getBalance() {
        return balance;
    }
}
