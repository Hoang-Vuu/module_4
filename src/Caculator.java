public class Caculator {
    private int value;

    public void reset() {
        value = 0;
    }

    public int getValue() {
        return value;
    }

    public int sumPositiveIntegers(int a, int b) throws IllegalArgumentException {
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("Negative integers are not allowed.");
        }
        return a + b;
    }
    public void add(int n) {
        // reject negatives, otherwise add to value
        if (n < 0) {
            throw new IllegalArgumentException("Negative integers are not allowed.");
        }
        value += n;
    }

}