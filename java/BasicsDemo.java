public class BasicsDemo {
    public static void main(String[] args) {
        // Narrowing to byte keeps only the low eight bits, so 257 becomes 1.
        int number = 257;
        System.out.println((byte) number);

        // parseInt accepts "100" but throws for "100 Dollars".
        String price = "100";
        int tax = 20;
        System.out.println(Integer.parseInt(price) + tax);
    }

    // Overloads share a name and differ in their parameter types.
    public static int add(int a, int b) {
        return a + b;
    }

    public static double add(double a, double b) {
        return a + b;
    }
}
