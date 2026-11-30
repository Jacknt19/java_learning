public class Main {
    public static void main(String[] args) {
        int n = 5;
        try {
            System.out.println(n + "! = " + Factorial.factorial(n));
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
