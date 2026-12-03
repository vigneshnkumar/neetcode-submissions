import java.util.HashMap;

public class StringPractice {
    public static int countChar(String text, char target) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }

    // Brute force uses O(n^2) time and O(1) extra space.
    public static char firstUniqueChar(String text) {
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            if (countChar(text, character) == 1) {
                return character;
            }
        }
        return '\0';
    }

    // Frequency counts trade O(k) space for O(n) expected time, with k distinct characters.
    public static char firstUniqueCharHashMap(String text) {
        HashMap<Character, Integer> frequencies = countFrequency(text);

        // Scan the original string to preserve the order of first occurrence.
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            if (frequencies.get(character) == 1) {
                return character;
            }
        }
        return '\0';
    }

    public static HashMap<Character, Integer> countFrequency(String text) {
        HashMap<Character, Integer> frequencies = new HashMap<>();
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            frequencies.put(character, frequencies.getOrDefault(character, 0) + 1);
        }
        return frequencies;
    }

    public static boolean isAnagram(String first, String second) {
        // Map equality compares character counts regardless of insertion order.
        return first.length() == second.length()
                && countFrequency(first).equals(countFrequency(second));
    }
}
