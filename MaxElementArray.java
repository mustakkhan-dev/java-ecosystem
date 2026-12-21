import java.util.Arrays;

public class MaxElementArray {
    public static void main(String[] args) {
        int[] arr = {42, 17, 93, 28, 65, 93, 11};

        int max = arr[0];
        int min = arr[0];
        int secondMax = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > max) {
                secondMax = max;
                max = num;
            } else if (num > secondMax && num < max) {
                secondMax = num;
            }
            if (num < min) {
                min = num;
            }
        }

        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Max element: " + max);
        System.out.println("Min element: " + min);
        System.out.println("Second largest: " + (secondMax == Integer.MIN_VALUE ? "N/A" : secondMax));
    }
}
