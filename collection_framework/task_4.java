package collection_framework;

import java.util.HashSet;

public class task_4 {

    public static void main(String[] args) {
        HashSet<String> emails = new HashSet<>();

        emails.add("arish@gmail.com");
        emails.add("kumar@gmail.com");
        emails.add("bala@gmail.com");
        emails.add("divya@gmail.com");
        emails.add("ezhil@gmail.com");
        emails.add("arish@gmail.com");

        System.out.println("Collection Used: HashSet");
        System.out.println("Registered Emails: " + emails);
    }
}
