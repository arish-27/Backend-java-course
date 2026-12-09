package collection_framework;

import java.util.ArrayList;

public class task_1 {

    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();

        marks.add(85);
        marks.add(90);
        marks.add(78);
        marks.add(90);
        marks.add(95);

        System.out.println("Collection Used: ArrayList");
        System.out.println("All Marks: " + marks);
        System.out.println("Mark at index 2: " + marks.get(2));
        System.out.println("Mark at index 4: " + marks.get(4));
    }
}
