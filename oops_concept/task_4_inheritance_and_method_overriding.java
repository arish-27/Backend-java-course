package oops_concept;

public class task_4_inheritance_and_method_overriding {

    static class Employee {

        String name;
        int id;

        Employee(String name, int id) {
            this.name = name;
            this.id = id;
        }

        void displayResponsibility() {
            System.out.println("General Employee Responsibility");
        }
    }

    static class Developer extends Employee {

        Developer(String name, int id) {
            super(name, id);
        }

        @Override
        void displayResponsibility() {
            System.out.println("Developer writes and maintains code");
        }
    }

    static class Manager extends Employee {

        Manager(String name, int id) {
            super(name, id);
        }

        @Override
        void displayResponsibility() {
            System.out.println("Manager manages the team and projects");
        }
    }

    public static void main(String[] args) {

        Developer d = new Developer("Arish", 101);
        Manager m = new Manager("Kumar", 102);

        System.out.println("Developer Name: " + d.name);
        System.out.println("Developer ID: " + d.id);
        d.displayResponsibility();

        System.out.println();

        System.out.println("Manager Name: " + m.name);
        System.out.println("Manager ID: " + m.id);
        m.displayResponsibility();
    }
}
