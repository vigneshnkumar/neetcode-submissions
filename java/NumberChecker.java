public class NumberChecker {
    public static void main(String[] args) {
        NumberChecker checker = new NumberChecker();
        System.out.println(checker.checkNumber(7));
    }

    public String checkNumber(int num) {
        if (num % 2 == 0) {
            return "Even";
        }
        return "Odd";
    }

    // The digit exercises below use non-negative inputs.
    public static int sumDigits(int number) {
        int sum = 0;
        while (number > 0) {
            // Modulo reads the last digit and integer division drops it.
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    // The reversed result must fit in an int.
    public static int reverseNumber(int number) {
        int reversed = 0;
        while (number > 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }
        return reversed;
    }

    public static boolean isPalindrome(int number) {
        return number == reverseNumber(number);
    }
}
