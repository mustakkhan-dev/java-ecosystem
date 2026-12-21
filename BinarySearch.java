import java.util.Arrays;

public class BinarySearch {
    static int binarySearchIterative(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    static int binarySearchRecursive(int[] arr, int target, int low, int high) {
        if (low > high) return -1;
        int mid = low + (high - low) / 2;
        if (arr[mid] == target) return mid;
        if (arr[mid] < target) return binarySearchRecursive(arr, target, mid + 1, high);
        return binarySearchRecursive(arr, target, low, mid - 1);
    }

    public static void main(String[] args) {
        int[] arr = {3, 8, 15, 23, 42, 56, 78, 91};
        int target = 42;
        System.out.println("Sorted array: " + Arrays.toString(arr));
        System.out.println("Iterative index of " + target + ": " + binarySearchIterative(arr, target));
        System.out.println("Recursive index of " + target + ": " + binarySearchRecursive(arr, target, 0, arr.length - 1));
    }
}
