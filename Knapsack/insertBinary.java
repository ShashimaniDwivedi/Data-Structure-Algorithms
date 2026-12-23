
import java.util.Arrays;

public class insertBinary {

    public static int binarySearch(int[] arr, int key, int low, int high) {

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] > key) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    public static void insertionSort(int[] arr) {

        for (int i = 1; i < arr.length; i++) {

            int key = arr[i];

            int pos = binarySearch(arr, key, 0, i - 1);

            // Shift elements towards right
            for (int j = i - 1; j >= pos; j--) {
                arr[j + 1] = arr[j];
            }

            // Insert key at correct position
            arr[pos] = key;
        }
    }

    public static void main(String[] args) {

        int[] arr = { 7, 3, 8, 2, 6 };

        insertionSort(arr);

        System.out.println(Arrays.toString(arr));
    }
}
