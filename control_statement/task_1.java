package control_statement;

public class task_1 {

    static void withdraw(int enteredPin, double amount, int correctPin, double balance) {
        if (enteredPin != correctPin) {
            System.out.println("Incorrect PIN");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal Successful. Remaining Balance: " + balance);
        }
    }

    public static void main(String[] args) {
        int correctPin = 1234;
        double balance = 10000;

        withdraw(1234, 3000, correctPin, balance);
        withdraw(1111, 3000, correctPin, balance);
        withdraw(1234, 15000, correctPin, balance);
    }
}
