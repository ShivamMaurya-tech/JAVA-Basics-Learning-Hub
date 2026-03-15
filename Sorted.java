import java.util.Arrays;

class Sorted {
    public static void main(String[] args) {
        int Arr[] = {2, 4, 7, 0, 1, 9};

        Arrays.sort(Arr);
        System.out.println("Sorted Array:");
        System.out.println(Arrays.toString(Arr));
        System.out.println("minimum element"+ Arr[0]);
        System.out.println("maximum element"+ Arr[5]);
    }
}