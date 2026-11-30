public class FactorialTest {
    public static void main(String[] args) {
        int failures = 0;
        failures += checkFactorial(0, 1L);
        failures += checkFactorial(1, 1L);
        failures += checkFactorial(2, 2L);
        failures += checkFactorial(4, 24L);
        failures += checkFactorial(5, 120L);
        failures += checkFactorial(20, 2_432_902_008_176_640_000L);

        if (failures != 0) {
            throw new AssertionError(failures + " factorial checks failed");
        }
        System.out.println("All factorial checks passed.");
    }

    private static int checkFactorial(int n, long expected) {
        try {
            long actual = Factorial.factorial(n);
            if (actual == expected) {
                return 0;
            }
            System.err.println("factorial(" + n + ") expected " + expected + ", got " + actual);
        } catch (RuntimeException | StackOverflowError error) {
            System.err.println("factorial(" + n + ") expected " + expected + ", got " + error);
        }
        return 1;
    }
}
