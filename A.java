import java.util.Scanner;

public class A {
    public void getInput() {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); // Taking the number of test cases
        sc.nextLine(); // Consuming leftover newline

        while (t-- > 0) {
            int a = sc.nextInt();
            sc.nextLine(); // Consume newline before reading string
            String s = sc.nextLine();

            System.out.println(a);
            System.out.println(s);
        }
        sc.close();
    }

    public static void main(String args[]) {
        A a=new A();
        a.getInput();
    }
}