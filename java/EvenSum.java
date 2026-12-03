public class EvenSum {
    public static void main(String[] args) {
        System.out.println(sumIfEven(1, 4));
        System.out.println(sumIfEven(2, 2));
        System.out.println(sumIfEven(0, 0));
        System.out.println(sumIfEven(-1, -4));
        System.out.println(sumIfEven(-2, -2));
    }

    // Returns -1 as a sentinel when the sum is odd.
    private static int sumIfEven(int a, int b) {
        int sum = a + b;
        if (sum % 2 == 0) {
            return sum;
        }
        return -1;
    }
}
