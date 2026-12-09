package oops_concept;

abstract class Payment {

    abstract void processPayment();
}

class UPIPayment extends Payment {

    @Override
    void processPayment() {
        System.out.println("Processing UPI Payment");
    }
}

class CreditCardPayment extends Payment {

    @Override
    void processPayment() {
        System.out.println("Processing Credit Card Payment");
    }
}

public class task_5_runtime_polymorphism {
    public static void main(String[] args) {

        Payment p;

        p = new UPIPayment();
        p.processPayment();

        p = new CreditCardPayment();
        p.processPayment();
    }
}
