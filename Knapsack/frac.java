public class frac {
    public static void bubbleSort(double[] arr, int n) {
        if (n <= 1)
            return;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] < arr[i + 1]) {
                double temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
            }
        }
        bubbleSort(arr, n - 1);
    }

    public static int fractionalKnapSack(int[] val, int[] wt, int capacity) {
        int ans = 0;
        int n = val.length;
        double[] ratio = new double[n];
        for (int i = 0; i < n; i++) {
            ratio[i] = (double) val[i] / wt[i];
        }
        bubbleSort(ratio, n);
        for (int i = 0; i < n; i++) {
            if (wt[i] <= capacity) {
                ans += val[i];
                capacity -= wt[i];
            } else {
                ans += ratio[i] * capacity;
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        int[] val = { 60, 100, 120 };
        int[] wt = { 10, 20, 30 };
        int capacity = 50;
        System.out.println("Maximum Profit is : " + fractionalKnapSack(val, wt, capacity));
    }
}
