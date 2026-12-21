import java.util.Arrays;

public class CountingSort {
    static int[] countingSort(int[] arr) {
        if (arr.length <= 1) return arr.clone();
        int min = arr[0], max = arr[0];
        for (int v : arr) {
            if (v < min) min = v;
            if (v > max) max = v;
        }
        int range = max - min + 1;
        int[] count = new int[range];
        int[] output = new int[arr.length];

        for (int v : arr) count[v - min]++;
        for (int i = 1; i < range; i++) count[i] += count[i - 1];
        for (int i = arr.length - 1; i >= 0; i--) {
            int v = arr[i];
            output[count[v - min] - 1] = v;
            count[v - min]--;
        }
        return output;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, -2, 8, 3, 3, 1, -2};
        System.out.println("Original: " + Arrays.toString(arr));
        System.out.println("Sorted:   " + Arrays.toString(countingSort(arr)));
    }
}
