import java.util.Arrays;

public class Bubblewrittensort {

	public static void main(String[] args) {
		int arr[]= {2,4,7,0,1,9};
		System.out.println("Original Array");
		System.out.println(Arrays.toString(arr));
		System.out.println("sorted  Array");
        sorting(arr);
        printing(arr);
		
	}
      
public static void sorting(int arr[]){
    int n=arr.length; 
    for(int i=0;i<n-1;i++){
        for(int j=0;j<n-i-1;j++){
            if(arr[j]>arr[j+1]){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
    }

    }
    public static void printing(int arr[]){
        for(int i:arr){
            System.out.print((i+" "));
        }
        System.out.println();



    }

}



