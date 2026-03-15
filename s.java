import java.util.*;

public class Maxmin1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the size of the array:");
        int size = sc.nextInt();
        int num[] = new int[size];
        
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {  // Fixed condition: i < size
            num[i] = sc.nextInt();
        }

        sc.close(); // Closing scanner after input operations

        System.out.println("Array elements are:");
        for (int i = 0; i < size; i++) {
            System.out.println(num[i]);
        }
    }
}