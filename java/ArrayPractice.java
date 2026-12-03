import java.util.HashMap;
import java.util.HashSet;

public class ArrayPractice {
    public static int countServerError(int[] codes) {
        int count = 0;
        for (int code : codes) {
            if (isServerError(code)) {
                count++;
            }
        }
        return count;
    }

    // Returns the first matching index, or -1 if no code is a server error.
    public static int findFirstServerError(int[] codes) {
        for (int i = 0; i < codes.length; i++) {
            if (isServerError(codes[i])) {
                return i;
            }
        }
        return -1;
    }

    private static boolean isServerError(int code) {
        return code >= 500 && code <= 599;
    }

    // Returns the first value encountered twice, or -1 if there is no repeat.
    public static int findFirstDuplicate(int[] numbers) {
        HashSet<Integer> seen = new HashSet<>();
        for (int number : numbers) {
            // add returns false for an existing value, avoiding a scan of earlier entries.
            if (!seen.add(number)) {
                return number;
            }
        }
        return -1;
    }

    public static int countStatusCode(int[] codes, int target) {
        // Build frequencies as a map exercise. A single target could use one counter.
        HashMap<Integer, Integer> frequencies = new HashMap<>();
        for (int code : codes) {
            frequencies.put(code, frequencies.getOrDefault(code, 0) + 1);
        }
        return frequencies.getOrDefault(target, 0);
    }
}
