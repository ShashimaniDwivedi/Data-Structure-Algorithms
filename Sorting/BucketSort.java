
import java.util.*;

public class BucketSort {
    public static void main(String[] args) {

        int[] arr = { 4, 2, 3, 1, 5, 2, 3 };

        int max = 5;

        // Create buckets
        ArrayList<Integer>[] bucket = new ArrayList[max + 1];

        // Initialize buckets
        for (int i = 0; i <= max; i++) {
            bucket[i] = new ArrayList<>();
        }

        // Put elements into buckets
        for (int num : arr) {
            bucket[num].add(num);
        }

        // Collect elements from buckets
        int index = 0;

        for (int i = 0; i <= max; i++) {
            for (int num : bucket[i]) {
                arr[index++] = num;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
