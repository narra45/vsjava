public class Methods {
    public static void main(String[] args) {

        Methods m = new Methods();
        System.out.println(m.add(10, 15));
        System.out.println(m.add(2.5, 45));

        greet();

    }

    // Method overloading

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
    // static method

    public static void greet() {
        System.out.println("hello wrold");
    }

}
