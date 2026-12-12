public class Main {
    public static void main(String[] args) {
        int n = 5;
        Calculator cal = new Calculator();
        Car.Engine engine = new Car.Engine();
        Car.Wheel wheel = new Car.Wheel();
   
        try {
            System.out.println(n + "! = " + Factorial.factorial(n));
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
