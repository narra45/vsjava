public class Variablesandatatypes {
    public static void main(String[] args) {

        Variablesandatatypes obj = new Variablesandatatypes();

        // Calling non-static method using object
        obj.show();

        // Calling static method
        staticMethod();

    }

    // Global variable (instance variable)
    static int globalVar = 10;

    int a =5;

    // Static method
    static void staticMethod() {
        // System.out.println(a);
        System.out.println("This is a static method");
    }

    // Non-static method
    void show() {
        // Local variable
        int localVar = 20;
        System.out.println(a);

        System.out.println("Global Variable: " + globalVar);
        System.out.println("Local Variable: " + localVar);
    }

}

// Java Data Types

// 1. Primitive Data Types

// byte -> 1 byte, stores whole numbers from -128 to 127
// short -> 2 bytes, stores whole numbers from -32,768 to 32,767
// int -> 4 bytes, stores whole numbers
// long -> 8 bytes, stores large whole numbers

// float -> 4 bytes, stores decimal numbers
// double -> 8 bytes, stores large decimal numbers

// char -> 2 bytes, stores a single character (Unicode)
// boolean -> 1 bit, stores true or false

// 2. Non-Primitive (Reference) Data Types

// String -> stores sequence of characters
// Array -> stores multiple values of same type
// Class -> blueprint for creating objects
// Object -> instance of a class
// Interface -> used to achieve abstraction
