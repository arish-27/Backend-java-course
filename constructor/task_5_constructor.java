package constructor;

class StudentRecord {

    int rollNumber;
    String studentName;
    int marks;

    
    StudentRecord(int roll, String name, int mark) {
        rollNumber = roll;
        studentName = name;
        marks = mark;
    }

    StudentRecord(StudentRecord s) {
        rollNumber = s.rollNumber;
        studentName = s.studentName;
        marks = s.marks;
    }

    void displayDetails() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + marks);
        System.out.println("-------------------");
    }
}

public class task_5_constructor {
    public static void main(String[] args) {

        
        StudentRecord s1 = new StudentRecord(101, "Arun", 85);

       
        StudentRecord s2 = new StudentRecord(s1);

        
        s2.marks = 95;

        System.out.println("Original Student Details:");
        s1.displayDetails();

        System.out.println("Copied Student Details:");
        s2.displayDetails();
    }
}
