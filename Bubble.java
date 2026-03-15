public class Bubble{

    public static void main(String[] args) {
        int[] arr = {5, 1, 4, 2, 8};

        System.out.println("Original Array:");
        printArray(arr);

        // Start time
        long startTime = System.nanoTime();

        // Perform Bubble Sort
       // bubbleSort(arr);

        // End time
        long endTime = System.nanoTime();

        System.out.println("Sorted Array:");
        bubbleSort(arr);
        printArray(arr);

        // Print time taken
        long duration = endTime - startTime;
        System.out.println("Time taken: " + duration + " nanoseconds");
        

    }

    // Bubble Sort function
    public static void bubbleSort(int[] arr) {
        int n = arr.length;

        // Outer loop: runs n-1 times
        for (int i = 0; i < n - 1; i++) {
            // Inner loop: compares adjacent elements
            for (int j = 0; j < n - i - 1; j++) {
                // If elements are in wrong order, swap them
                if (arr[j] > arr[j + 1]) {
                    // Swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Function to print the array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
