package oops_concept;

class Student {
    Student(String name) {
        System.out.println("Name: " + name);
    }

    Student(String name, int age) {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class task_1_constructor_overloading {
    public static void main(String[] args) {
        new Student("Arish");
        new Student("Arish", 23);
    }
}
