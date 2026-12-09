package map;

import java.util.LinkedHashMap;

public class task_2 {

    public static void main(String[] args) {
        LinkedHashMap<Integer, String> orders = new LinkedHashMap<>();

        orders.put(501, "Laptop");
        orders.put(502, "Phone");
        orders.put(503, "Headphones");
        orders.put(504, "Keyboard");
        orders.put(505, "Mouse");

        orders.put(502, "Tablet");

        System.out.println("Customer Orders: " + orders);
    }
}
