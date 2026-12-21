import java.util.Arrays;

public class BubbleInsertionSelectionSort {
    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }
    }

    public static void main(String[] args) {
        int[] base = {29, 10, 14, 37, 13};
        int[] a = Arrays.copyOf(base, base.length);
        int[] b = Arrays.copyOf(base, base.length);
        int[] c = Arrays.copyOf(base, base.length);

        bubbleSort(a);
        insertionSort(b);
        selectionSort(c);

        System.out.println("Original:  " + Arrays.toString(base));
        System.out.println("Bubble:    " + Arrays.toString(a));
        System.out.println("Insertion: " + Arrays.toString(b));
        System.out.println("Selection: " + Arrays.toString(c));
    }
}
