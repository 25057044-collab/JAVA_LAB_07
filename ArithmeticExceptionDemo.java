public class ArithmeticExceptionDemo {
    public static void main(String[] args) {
        try {
            int a = 10, b = 0;   // division by zero
            int c = a / b;
            System.out.println("Result: " + c);

        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught by try-catch-finally block");

        } finally {
            System.out.println("Finally block executed");
        }
    }
}

