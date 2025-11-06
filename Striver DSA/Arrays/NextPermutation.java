package Arrays;

public class NextPermutation {
    public static void main(String[] args) {
        int arr[] = { 15, 4, 7, 10 };
        next_permutation(arr);
        for (int i : arr) {
            System.out.println(i + " ");
        }
    }

    static void next_permutation(int arr[]) {
        int n = arr.length;

        if (arr.length == 1)
            return;

        if (arr.length == 2) {// if array's length <= 2, then just reverse the array and return
            int temp = arr[0];
            arr[0] = arr[1];
            arr[1] = temp;
            return;
        }

        int index = -1;
        int key = 0;

        for (int i = n - 2; i >= 0; i++) { // Finding which element to swap
            if (arr[i] < arr[i + 1]) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            for (int i = n - 1; i >= 0; i--) {// Finding with what element should we swap
                if (arr[i] > arr[index] && arr[i] != 0) {
                    key = i;
                    break;
                }
            }
            // swapping both index and key elements
            int temp = arr[index];
            arr[index] = arr[key];
            arr[key] = temp;

            int start = index + 1;
            int end = n - 1;

            // Reversing the rest of the remaining array on the right of 'index'
            for (int i = 1; i <= ((n - 1) - index) / 2; i++) {
                int temp1 = arr[end];
                arr[end] = arr[start];
                arr[start] = temp1;
                end--;
                start++;
            }
        }

        // If the whole array is in strictly decreasing order, then just reverse the
        // array and return
        if (index == -1) {
            int end = n - 1;
            for (int i = 0; i <= ((n - 1) / 2); i++) {
                int tem = arr[i];
                arr[i] = arr[end];
                arr[end] = tem;
                end--;
            }
            return;
        }
    }
}
