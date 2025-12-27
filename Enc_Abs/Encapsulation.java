package oop.Enc_Abs;
class BankAccount{
    private double balance;//hidden data
    public void deposit(double amount){
        balance += amount;
    }
    public double getBalance(){
        return balance;//controlled access
    }
}
public class Encapsulation {
    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        b.deposit(10000);
        double ans = b.getBalance();
        System.out.println(ans);
    }
}

/*
 * In this above program we hide data using private and return we get data using getmethod.
 */