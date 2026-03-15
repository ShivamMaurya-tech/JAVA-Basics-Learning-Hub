public class Sum {
    int a;
    int b;

    void getdata(int x, int y) {
        a = x;
        b = y;
    }

    void Display() {
        int C = a + b;
        System.out.println("Sum is: " + C);
    }

    public static void main(String args[]) {
        Sum S1 = new Sum();
        S1.getdata(2, 4);
        S1.Display();
    }
}