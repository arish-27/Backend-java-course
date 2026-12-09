package inheritance;

public class task_1 {

    static class Employee {
        String name;
        double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }
    }

    static class Developer extends Employee {
        String programmingLanguage;

        Developer(String name, double salary, String programmingLanguage) {
            super(name, salary);
            this.programmingLanguage = programmingLanguage;
        }

        void displayDetails() {
            System.out.println("Developer Name: " + name);
            System.out.println("Salary: " + salary);
            System.out.println("Programming Language: " + programmingLanguage);
        }
    }

    static class Tester extends Employee {
        String testingTool;

        Tester(String name, double salary, String testingTool) {
            super(name, salary);
            this.testingTool = testingTool;
        }

        void displayDetails() {
            System.out.println("Tester Name: " + name);
            System.out.println("Salary: " + salary);
            System.out.println("Testing Tool: " + testingTool);
        }
    }

    public static void main(String[] args) {
        Developer d = new Developer("Arish", 60000, "Java");
        Tester t = new Tester("Kumar", 45000, "Selenium");

        d.displayDetails();
        System.out.println();
        t.displayDetails();
    }
}
