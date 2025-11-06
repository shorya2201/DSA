import java.util.Scanner;

public class SelectionSort {
    // TC-> O(N^2) SC-> O(1)
    // The Algorithms works on basis of:
    // Get the minimum element from the array and swap it

    public static void selectionSort(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            int minIndex = i; // Assume the first element is the minimum
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j; // Update minIndex if a smaller element is found
                }
            }
            // Swap the found minimum element with the first element
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array:");
        int size = sc.nextInt();
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.println("Enter elements of the array:");
            int n = sc.nextInt();
            arr[i] = n;
        }
        sc.close();
        selectionSort(arr);
        System.out.println("Sorted");
        System.out.println("Sorted Array:");
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
