package collection_framework;

import java.util.Stack;

public class task_5 {

    public static void main(String[] args) {
        Stack<String> operations = new Stack<>();

        operations.push("Type Hello");
        operations.push("Type World");
        operations.push("Bold Text");
        operations.push("Italic Text");
        operations.push("Delete Line");

        System.out.println("Collection Used: Stack");
        System.out.println("All Operations: " + operations);
        System.out.println("Latest Operation: " + operations.peek());
        System.out.println("Undo Operation: " + operations.pop());
        System.out.println("Remaining Operations: " + operations);
    }
}
