public class StockSpan {
    public static void main(String[] args) {
        int[] arr = { 30, 20, 25, 28, 27, 29 };
        for (int i = 0; i < arr.length; i++) {
            int span = 1;
            for (int j = i - 1; j >= 0 && arr[j] <= arr[i]; j--) {
                span++;
            }
            System.out.print(span + " ");
        }
    }
}
