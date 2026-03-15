import java.util.*;
public class Maxmin1 {
public static void main(String args[]) {
	Scanner sc=new Scanner(System.in);
	int size=sc.nextInt();
	int num[]=new int[size];
	System.out.println("enter the elements of array");
	for(int i=0;i<=size;i++) {
		num[i]=sc.nextInt();
	}
	sc.close();

	
	System.out.println("array elements are\n");
	for(int i=0;i<size;i++) {
		System.out.println(num[i]);
	}
	}

}
