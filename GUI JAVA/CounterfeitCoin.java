public class CounterfeitCoin {

    static int findCounterfeit(int[] coins, int low, int high) {

        // Only one coin remains
        if (low == high) {
            return low;
        }

        int n = high - low + 1;

        int third = n / 3;

        int mid1 = low + third - 1;
        int mid2 = mid1 + third;

        int sum1 = 0;
        int sum2 = 0;

        // Weigh first group against second group
        for (int i = low; i <= mid1; i++) {
            sum1 += coins[i];
        }

        for (int i = mid1 + 1; i <= mid2; i++) {
            sum2 += coins[i];
        }

        // First group is lighter
        if (sum1 < sum2) {
            return findCounterfeit(coins, low, mid1);
        }

        // Second group is lighter
        else if (sum2 < sum1) {
            return findCounterfeit(coins, mid1 + 1, mid2);
        }

        // Both groups are equal
        else {
            return findCounterfeit(coins, mid2 + 1, high);
        }
    }

    public static void main(String[] args) {

        int[] coins = {10, 10, 10, 10, 9, 10, 10, 10, 10};

        int index = findCounterfeit(coins, 0, coins.length - 1);

        System.out.println("Counterfeit coin: " + (index + 1));
    }
}