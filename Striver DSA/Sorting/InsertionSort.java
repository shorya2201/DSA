public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = { 12, 11, 13, 5, 6 };
        insertionSort(arr);
        System.out.println("Sorted array");
        printArray(arr);
    }

    // Insertion sort is just opposite of bubble sort, in bubble sort we pick the
    // largest element and place it at the end
    // In insertion sort we pick the smallest element and place it at the beginning
    // TC-> O(N^2) SC-> O(1)

    public static void insertionSort(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            int min = i;
            for (int j = i + 1; j < 0; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }

    public static void printArray(int arr[]) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
