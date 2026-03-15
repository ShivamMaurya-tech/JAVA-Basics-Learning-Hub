class Emp{
    int empid;
    String name;
    float salary;

    void getdata(int x, String y, float z) {
        empid = x;
        name = y;  
        salary = z; 
    }

    void display() {
        System.out.println("Employee ID: " + empid);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Test {
    public static void main(String[] args) {
        Emp t = new Emp();

        t.getdata(50, "Shivam Maurya", 5000000);
        t.display();
    }
}