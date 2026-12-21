import java.util.Arrays;

public class InsertDeleteArray {
    static int[] insertAt(int[] arr, int index, int value) {
        if (index < 0 || index > arr.length) {
            throw new IndexOutOfBoundsException("Invalid insert index: " + index);
        }
        int[] result = new int[arr.length + 1];
        for (int i = 0, j = 0; i < result.length; i++) {
            if (i == index) {
                result[i] = value;
            } else {
                result[i] = arr[j++];
            }
        }
        return result;
    }

    static int[] deleteAt(int[] arr, int index) {
        if (index < 0 || index >= arr.length) {
            throw new IndexOutOfBoundsException("Invalid delete index: " + index);
        }
        int[] result = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != index) {
                result[j++] = arr[i];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println("Original: " + Arrays.toString(arr));

        arr = insertAt(arr, 2, 25);
        System.out.println("After inserting 25 at index 2: " + Arrays.toString(arr));

        arr = deleteAt(arr, 4);
        System.out.println("After deleting index 4: " + Arrays.toString(arr));
    }
}
