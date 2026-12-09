package map;

import java.util.HashMap;

public class task_1 {

    public static void main(String[] args) {
        HashMap<Integer, String> employees = new HashMap<>();

        employees.put(101, "Arish");
        employees.put(102, "Bala");
        employees.put(103, "Kumar");
        employees.put(104, "Divya");
        employees.put(105, "Ezhil");

        employees.put(102, "Karthik");

        System.out.println("Employee Records: " + employees);
    }
}
