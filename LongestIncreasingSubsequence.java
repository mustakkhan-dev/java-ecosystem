import java.util.Arrays;

public class LongestIncreasingSubsequence {
    // Patience sorting approach: O(n log n) time
    static int lisLength(int[] nums) {
        int[] tails = new int[nums.length];
        int len = 0;
        for (int num : nums) {
            int pos = Arrays.binarySearch(tails, 0, len, num);
            if (pos < 0) pos = -(pos + 1);
            tails[pos] = num;
            if (pos == len) len++;
        }
        return len;
    }

    public static void main(String[] args) {
        int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("LIS length: " + lisLength(nums));
    }
}
