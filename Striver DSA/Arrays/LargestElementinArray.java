package Arrays;

public class LargestElementinArray {
    public static void main(String[] args) {
        int arr[] = { 1, 8, 3, 98, 458, 658, 15, 98 };
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max)
                max = arr[i];
        }
        System.out.println("Largest Element in the array is: " + max);
    }
}
