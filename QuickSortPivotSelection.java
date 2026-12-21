import java.util.Arrays;
import java.util.Random;

public class QuickSortPivotSelection {
    enum PivotStrategy { FIRST, LAST, MIDDLE, RANDOM }

    private static final Random RANDOM = new Random(42);

    static void quickSort(int[] arr, int low, int high, PivotStrategy strategy) {
        if (low < high) {
            int pivotIndex = choosePivotIndex(low, high, strategy);
            swap(arr, pivotIndex, high);
            int p = partition(arr, low, high);
            quickSort(arr, low, p - 1, strategy);
            quickSort(arr, p + 1, high, strategy);
        }
    }

    static int choosePivotIndex(int low, int high, PivotStrategy strategy) {
        return switch (strategy) {
            case FIRST -> low;
            case LAST -> high;
            case MIDDLE -> low + (high - low) / 2;
            case RANDOM -> low + RANDOM.nextInt(high - low + 1);
        };
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] base = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("Original: " + Arrays.toString(base));

        for (PivotStrategy strategy : PivotStrategy.values()) {
            int[] copy = Arrays.copyOf(base, base.length);
            quickSort(copy, 0, copy.length - 1, strategy);
            System.out.printf("Sorted (%-6s pivot): %s%n", strategy, Arrays.toString(copy));
        }
    }
}
