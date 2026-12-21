import java.util.ArrayList;
import java.util.List;

public class RabinKarpStringMatching {
    static List<Integer> search(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        int n = text.length(), m = pattern.length();
        if (m == 0 || m > n) return matches;

        final long base = 256;
        final long mod = 1_000_000_007;
        long h = 1;
        for (int i = 0; i < m - 1; i++) h = (h * base) % mod;

        long patHash = 0, winHash = 0;
        for (int i = 0; i < m; i++) {
            patHash = (patHash * base + pattern.charAt(i)) % mod;
            winHash = (winHash * base + text.charAt(i)) % mod;
        }

        for (int i = 0; i <= n - m; i++) {
            if (patHash == winHash && text.regionMatches(i, pattern, 0, m)) {
                matches.add(i);
            }
            if (i < n - m) {
                winHash = (base * (winHash - text.charAt(i) * h) + text.charAt(i + m)) % mod;
                if (winHash < 0) winHash += mod;
            }
        }
        return matches;
    }

    public static void main(String[] args) {
        String text = "JAVA AND JAVASCRIPT USE JAVA CONCEPTS";
        String pattern = "JAVA";
        System.out.println("Pattern \"" + pattern + "\" found at indices: " + search(text, pattern));
    }
}
