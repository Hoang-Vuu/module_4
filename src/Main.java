public class Main {
    public static void main(String[] args) {
        Caculator c = new Caculator();

        c.add(5);
        c.add(10);
        System.out.println("Value = " + c.getValue()); // 15

        c.reset();
        System.out.println("After reset = " + c.getValue()); // 0

        int result = c.sumPositiveIntegers(3, 7);
        System.out.println("Sum = " + result); // 10

        try {
            c.sumPositiveIntegers(-1, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
    }
}