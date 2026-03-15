abstract class B { 
    public void display() { 
        System.out.println("hello"); 
    } 
} 

class Test extends B { 
    public static void main(String args[]) { 
        Test a = new Test(); 
        a.display(); 
    } 
}