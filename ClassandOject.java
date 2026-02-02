public class ClassandOject {
    public static void main(String[] args) {

        Student s = new Student();// this is the object
        Student s1 = new Student(); // we can create many objects

        s.insertdata(12, "reddy");
        s1.insertdata(21, "srikanth");

        s.display();
        s1.display();

    }
}

class Student {
    int rollnumber;
    String name;

    void insertdata(int rollnumber, String name) {
        this.rollnumber = rollnumber;
        this.name = name;

    }

    void display() {
        System.out.println(rollnumber + " " + name);
    }

}
