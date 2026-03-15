class Abc {
    int l; // Corrected 'a' to 'l' for consistency
    int b;

    void getdata(int x, int y) {
        l = x; // Removed semicolon before method definition
        b = y;
    }

    void area() {
        int a= l * b; // Removed the underscore after "area"
        System.out.print("Area is " + a); // Corrected output message
    }
}

class Test {
    public static void main(String args[]) { // Fixed "publid" to "public"
      Abc t = new Abc(); // Corrected 'Test Abc' to 'Abc obj'
   t.getdata(5, 6);
     t.area();
    }
}