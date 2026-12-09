package collection_framework;

import java.util.LinkedList;
import java.util.ListIterator;

public class task_2 {

    public static void main(String[] args) {
        LinkedList<String> playlist = new LinkedList<>();

        playlist.add("Song A");
        playlist.add("Song B");
        playlist.add("Song C");
        playlist.add("Song D");
        playlist.add("Song E");

        playlist.addFirst("Intro Track");
        playlist.removeLast();

        System.out.println("Collection Used: LinkedList");
        System.out.println("Playlist: " + playlist);

        ListIterator<String> iterator = playlist.listIterator();
        System.out.println("Forward Navigation:");
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("Backward Navigation:");
        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
    }
}
