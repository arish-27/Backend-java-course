package oops_concept;

class BankAccount {

    private String accountHolderName;
    private double balance;

    BankAccount(String name, double amount) {
        accountHolderName = name;
        balance = amount;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountHolderName(String name) {
        accountHolderName = name;
    }

    public void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class task_3_encapsulation {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("Arish", 10000);

        System.out.println("Account Holder: " + account.getAccountHolderName());
        System.out.println("Balance: " + account.getBalance());

        account.withdraw(3000);

        System.out.println("Remaining Balance: " + account.getBalance());
    }
}