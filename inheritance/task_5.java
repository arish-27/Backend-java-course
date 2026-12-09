package inheritance;

public class task_5 {

    static class Person {
        String name;
        int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }

    static class Student extends Person {
        int rollNumber;

        Student(String name, int age, int rollNumber) {
            super(name, age);
            this.rollNumber = rollNumber;
        }

        void displayDetails() {
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Roll Number: " + rollNumber);
        }
    }

    public static void main(String[] args) {
        Student s = new Student("Arish", 23, 1001);
        s.displayDetails();
    }
}
