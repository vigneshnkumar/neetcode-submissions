public class TestPractice {
    public static void main(String[] args) {
        System.out.println("Hello");
        // An instance method called from static main needs an object.
        TestPractice practice = new TestPractice();
        practice.add(2, 3);
    }

    public static void greet() {
        System.out.println("Welcome");
    }

    public void add(int a, int b) {
        System.out.println(a + b);
    }

    public static int addTwo(int a, int b) {
        return a + b;
    }

    public static void checkSum(int a, int b) {
        int sum = a + b;
        if (sum % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }

    public static int countPassedBeforeFailure(boolean[] results) {
        int passCount = 0;
        for (boolean passed : results) {
            if (!passed) {
                break;
            }
            passCount++;
        }
        return passCount;
    }

    public static double calculatePassPercentage(int passed, int total) {
        if (total <= 0) {
            return 0.0;
        }
        // Cast before dividing to preserve the fractional part.
        return (double) passed / total * 100;
    }
}
