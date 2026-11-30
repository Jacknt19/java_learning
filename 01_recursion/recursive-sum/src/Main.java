public class Main {
    public static void main(String[] args) {
        int n = 5;
        try {
            System.out.println("Sum from 1 to " + n + " = " + RecursiveSum.sumTo(n));
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
