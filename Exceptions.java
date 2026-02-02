
public class Exceptions {
    public static void main(String[] args) {

        try {
            int result = 10 / 0; // throws ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero: " + e);
        } finally {
            System.out.println("Finally block executed");
        }

    }
}
