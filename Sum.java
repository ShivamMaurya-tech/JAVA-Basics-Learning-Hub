class Sum {
    int a;
    int b;

    void getdata(int x, int y) {
        a = x;
        b = y;
    }

    void Display() {
        int Sum = a + b;
        System.out.println("SUM IS: " + Sum);
    }

    public static void main(String args[]) {
        Sum s1 = new Sum();
        s1.getdata(4, 5);
        s1.Display();
    }
}