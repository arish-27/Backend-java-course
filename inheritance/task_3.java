package inheritance;

public class task_3 {

    static class BankAccount {
        String accountHolder;
        double balance;

        BankAccount(String accountHolder, double balance) {
            this.accountHolder = accountHolder;
            this.balance = balance;
        }

        void displayAccountDetails() {
            System.out.println("Account Holder: " + accountHolder);
            System.out.println("Balance: " + balance);
        }
    }

    static class SavingsAccount extends BankAccount {
        double interestRate;

        SavingsAccount(String accountHolder, double balance, double interestRate) {
            super(accountHolder, balance);
            this.interestRate = interestRate;
        }

        void displaySavingsDetails() {
            displayAccountDetails();
            System.out.println("Interest Rate: " + interestRate + "%");
        }
    }

    static class PremiumSavingsAccount extends SavingsAccount {
        double cashbackLimit;

        PremiumSavingsAccount(String accountHolder, double balance, double interestRate, double cashbackLimit) {
            super(accountHolder, balance, interestRate);
            this.cashbackLimit = cashbackLimit;
        }

        void displayPremiumDetails() {
            displaySavingsDetails();
            System.out.println("Cashback Limit: " + cashbackLimit);
        }
    }

    public static void main(String[] args) {
        PremiumSavingsAccount acc = new PremiumSavingsAccount("Arish", 50000, 6.5, 2000);
        acc.displayPremiumDetails();
    }
}
