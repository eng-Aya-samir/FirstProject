package dayFour;

public class BankAccount {
    //Encapsulation : bundling data(fields) and method (function) that operate on the date into asingle unit or class
    //principles:Date hiding ,control access , Access modifiers
    private double balance ;
    // field{
    //constructor
    public BankAccount(double initialBalance) {
        //throw exception if initial balance is negative
        balance= initialBalance;
        if (initialBalance < 0) {

            throw new IllegalArgumentException(" Initial balance cannot be negative ");
        }

        balance = initialBalance;
    }

 // setter: to modify private  field with validation
    public void setBalance(double amount) { // set no return type such get
        if(balance >0)
        balance += amount; // balance = balance + amount
    }
    //getter :to access private field
    public double getBalance() {
        return balance;
    }


}

