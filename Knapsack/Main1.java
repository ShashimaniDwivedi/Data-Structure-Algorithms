
import java.util.Arrays;
import java.util.Comparator;

class Item {
    int weight;
    int value;

    Item(int weight, int value) {
        this.weight = weight;
        this.value = value;
    }
}

public class Main1 {

    public static double fractionalKnapsack(
            int W, Item[] items) {

        // Sort items by value/weight ratio in descending order
        Arrays.sort(items, (a, b) -> Double.compare(
                (double) b.value / b.weight,
                (double) a.value / a.weight));

        double totalValue = 0.0;

        for (Item item : items) {

            if (W == 0) {
                break;
            }

            if (item.weight <= W) {
                // Take the complete item
                totalValue += item.value;
                W -= item.weight;

            } else {
                // Take a fraction of the item
                totalValue += (double) item.value
                        * W / item.weight;

                W = 0;
            }
        }

        return totalValue;
    }

    public static void main(String[] args) {

        Item[] items = {
                new Item(10, 60),
                new Item(20, 100),
                new Item(30, 120)
        };

        int W = 50;

        System.out.println(
                fractionalKnapsack(W, items));
    }
}
