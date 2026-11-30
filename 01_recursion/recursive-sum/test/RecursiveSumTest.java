public class RecursiveSumTest {
    public static void main(String[] args) {
        int failures = 0;
        failures += checkSum(0, 0);
        failures += checkSum(1, 1);
        failures += checkSum(2, 3);
        failures += checkSum(4, 10);
        failures += checkSum(5, 15);
        failures += checkSum(100, 5050);
        if (failures != 0) {
            throw new AssertionError(failures + " recursive sum checks failed");
        }
        System.out.println("All recursive sum checks passed.");
    }

    private static int checkSum(int n, int expected) {
        try {
            int actual = RecursiveSum.sumTo(n);
            if (actual == expected) {
                return 0;
            }
            System.err.println("sumTo(" + n + ") expected " + expected + ", got " + actual);
        } catch (RuntimeException | StackOverflowError error) {
            System.err.println("sumTo(" + n + ") expected " + expected + ", got " + error);
        }
        return 1;
    }
}
