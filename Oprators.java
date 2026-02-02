public class Oprators {
    public static void main(String[] args) {

        // arithmetic operator
        int a = 10;
        int b = 5;
        System.out.println("Int Example : " + (a + b));

        // arithmetic operator
        double x = 8.5;
        double y = 2.5;
        System.out.println("Double Example : " + (x / y));

        // logical operator
        boolean isJavaEasy = true;
        boolean isPracticeNeeded = true;
        System.out.println("Boolean Example : " + (isJavaEasy && isPracticeNeeded));

        // comparison operator
        char ch1 = 'A';
        char ch2 = 'B';
        System.out.println("Char Example : " + (ch1 < ch2));

        // unary operator
        int num = 5;

        System.out.println("Unary Operator:");
        System.out.println("Original value: " + num);
        System.out.println("After ++num: " + (++num)); // increases value by 1

        System.out.println();

    }
}
