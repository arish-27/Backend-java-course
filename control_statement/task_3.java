package control_statement;

public class task_3 {

    static void checkGrade(int marks) {
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks");
        } else if (marks >= 90) {
            System.out.println("Marks: " + marks + " - Grade: A");
        } else if (marks >= 75) {
            System.out.println("Marks: " + marks + " - Grade: B");
        } else if (marks >= 50) {
            System.out.println("Marks: " + marks + " - Grade: C");
        } else {
            System.out.println("Marks: " + marks + " - Grade: Fail");
        }
    }

    public static void main(String[] args) {
        checkGrade(95);
        checkGrade(80);
        checkGrade(62);
        checkGrade(35);
        checkGrade(110);
    }
}
