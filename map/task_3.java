package map;

import java.util.TreeMap;

public class task_3 {

    public static void main(String[] args) {
        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(105, "Ezhil");
        students.put(101, "Arish");
        students.put(104, "Divya");
        students.put(102, "Bala");
        students.put(103, "Kumar");

        System.out.println("Student Records (Ascending Order): " + students);
    }
}
