public class Constructers {
    public static void main(String[] args) {

        Student1 s = new Student1(10);
        Student1 s1 = new Student1();

    }
}

class Student1 {

    // default constructer

    Student1() {
        System.out.println("hello");
    }

    Student1(int a) {
        System.out.println("my roll number is" + a);

    }
}
