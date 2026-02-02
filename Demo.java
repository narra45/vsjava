
public class Demo {

    int a = 60;

    public int add(int b) {
        

        int sum = this.a + b;
        return sum;
    }

    public static void main(String args[]) {
        

        Demo obj = new Demo();
        int result = obj.add(20);
        System.out.println(result);
        System.out.println(obj.a);
        

    }
}
