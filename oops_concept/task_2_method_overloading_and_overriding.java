package oops_concept;

public class task_2_method_overloading_and_overriding {

    static class Calculator {

        int add(int a, int b) {
            return a + b;
        }

        double add(double a, double b) {
            return a + b;
        }
    }

    static class Employee {

        void calculateBonus() {
            System.out.println("Employee bonus calculation");
        }
    }

    static class Manager extends Employee {

        @Override
        void calculateBonus() {
            System.out.println("Manager bonus calculation");
        }
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println("Integer Addition: " + c.add(10, 20));
        System.out.println("Decimal Addition: " + c.add(10.5, 20.5));

        Employee e = new Manager();
        e.calculateBonus();
    }
}
