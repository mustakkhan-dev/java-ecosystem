import java.util.Arrays;
import java.util.Comparator;

public class FractionalKnapsackGreedy {
    record Item(int value, int weight) {
        double ratio() { return (double) value / weight; }
    }

    static double maxValue(Item[] items, int capacity) {
        Arrays.sort(items, Comparator.comparingDouble(Item::ratio).reversed());
        double total = 0.0;
        int remaining = capacity;
        for (Item item : items) {
            if (remaining == 0) break;
            if (item.weight() <= remaining) {
                total += item.value();
                remaining -= item.weight();
            } else {
                total += item.ratio() * remaining;
                remaining = 0;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Item[] items = {new Item(60, 10), new Item(100, 20), new Item(120, 30)};
        System.out.printf("Max fractional knapsack value (cap=50): %.2f%n", maxValue(items, 50));
    }
}
