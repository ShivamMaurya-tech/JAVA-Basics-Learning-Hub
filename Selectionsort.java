import java.util.Arrays;
public class Selectionsort {
    
    public static void main(String args[]){
        int arr[]={7,8,3,1,2};
System.out.println("original array are:");
System.out.println(Arrays.toString(arr));

    
   
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int smallest=i;                  // smallest value will first index at 0
            for(int j=i+1;j<n;j++){          // this loop is used from index at 1 to the end index
                if(arr[smallest]>arr[j]){      //comparision between index 0 and index 1
                    smallest=j;}                //changes smallest values from here     
                     // if exists above condition then swap these two indexes resoective to values
                }
                    int temp=arr[smallest];
                    arr[smallest]=arr[i];
                    arr[i]=temp;
                }
            
    
   
    //fro print the sorted array

    for(int i=0;i<n;i++){
        System.out.print(arr[i]+ " ");
    }
   // System.out.println();
}
}
