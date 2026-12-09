package strings;

public class task_5 {

    public static void main(String[] args) {
        String str = "aabbcccdddd";
        int[] freq = new int[256];

        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        int firstMax = 0;
        int secondMax = 0;
        char secondChar = ' ';

        for (int i = 0; i < 256; i++) {
            if (freq[i] > firstMax) {
                firstMax = freq[i];
            }
        }

        for (int i = 0; i < 256; i++) {
            if (freq[i] > secondMax && freq[i] < firstMax) {
                secondMax = freq[i];
                secondChar = (char) i;
            }
        }

        System.out.println(secondChar + " (frequency: " + secondMax + ")");
    }
}
