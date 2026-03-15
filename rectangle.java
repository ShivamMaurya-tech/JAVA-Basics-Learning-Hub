class Test {
    // The display method is marked public to allow access outside the class
    public void display() {
        System.out.print("hello");
    }

    public static void main(String[] args) {
        Test abc = new Test();
        abc.display(5);
    }
}
