package constructor;

class Student {
    int studentId;
    String studentName;
    String course;

    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Course: " + course);
    }
}

public class task_1_constructor {
    public static void main(String[] args) {

        Student s1 = new Student();

        s1.displayDetails();
    }
}
