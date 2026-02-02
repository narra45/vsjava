public class Polymorphism {
    public static void main(String[] args) {

        Derived D = new Derived();
        D.greet();

        maths a = new maths();
        a.add();
        a.add(1);
        a.add(4f);

    }
}

// METHOD OVERRIDING
class Baseclass {
    public void greet() {
        System.out.println("hello iam parent ");
    }

}

class Derived extends Baseclass {

    @Override
    public void greet() {

        System.out.println("hello i am child");
        super.greet();
    }

}

// METHOD OVERLOADING

class maths {
    void add() {
        System.out.println("helllll");

    }

    void add(int a) {
        System.out.println("hii");

    }

    void add(float b) {
        System.out.println("namaste");

    }
}
