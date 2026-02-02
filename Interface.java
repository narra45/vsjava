public class Interface {
    public static void main(String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        a1.sound();
        a2.sound();

    }
}

// interface InterfaceName {
// // constants
// int MAX = 100; // public static final by default

// // abstract methods
// void method1(); // public abstract by default

// // default methods (Java 8+)
// default void defaultMethod() {
// System.out.println("Default implementation");
// }

// // static methods (Java 8+)
// static void staticMethod() {
// System.out.println("Static method in interface");
// }

// // private methods (Java 9+)
// private void helper() {
// System.out.println("Helper method");
// }
// }

interface Animal {
    void sound();
}

class Dog implements Animal {
    @Override
    public void sound() {
        System.out.println("Dog barks");
    }
}

class Cat implements Animal {
    @Override
    public void sound() {
        System.out.println("Cat meows");
    }
}