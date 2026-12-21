import java.util.Arrays;

public class StrassenMatrixMultiply {
    // Divide-and-conquer Strassen's algorithm for square matrices of power-of-2 size
    static int[][] multiply(int[][] a, int[][] b) {
        int n = a.length;
        if (n == 1) return new int[][]{{a[0][0] * b[0][0]}};

        int k = n / 2;
        int[][] a11 = split(a, 0, 0, k), a12 = split(a, 0, k, k);
        int[][] a21 = split(a, k, 0, k), a22 = split(a, k, k, k);
        int[][] b11 = split(b, 0, 0, k), b12 = split(b, 0, k, k);
        int[][] b21 = split(b, k, 0, k), b22 = split(b, k, k, k);

        int[][] m1 = multiply(add(a11, a22), add(b11, b22));
        int[][] m2 = multiply(add(a21, a22), b11);
        int[][] m3 = multiply(a11, sub(b12, b22));
        int[][] m4 = multiply(a22, sub(b21, b11));
        int[][] m5 = multiply(add(a11, a12), b22);
        int[][] m6 = multiply(sub(a21, a11), add(b11, b12));
        int[][] m7 = multiply(sub(a12, a22), add(b21, b22));

        int[][] c11 = add(sub(add(m1, m4), m5), m7);
        int[][] c12 = add(m3, m5);
        int[][] c21 = add(m2, m4);
        int[][] c22 = add(sub(add(m1, m3), m2), m6);

        return join(c11, c12, c21, c22, n);
    }

    static int[][] add(int[][] x, int[][] y) {
        int n = x.length;
        int[][] r = new int[n][n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) r[i][j] = x[i][j] + y[i][j];
        return r;
    }

    static int[][] sub(int[][] x, int[][] y) {
        int n = x.length;
        int[][] r = new int[n][n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) r[i][j] = x[i][j] - y[i][j];
        return r;
    }

    static int[][] split(int[][] m, int rOff, int cOff, int k) {
        int[][] r = new int[k][k];
        for (int i = 0; i < k; i++) System.arraycopy(m[rOff + i], cOff, r[i], 0, k);
        return r;
    }

    static int[][] join(int[][] c11, int[][] c12, int[][] c21, int[][] c22, int n) {
        int k = n / 2;
        int[][] c = new int[n][n];
        for (int i = 0; i < k; i++) {
            System.arraycopy(c11[i], 0, c[i], 0, k);
            System.arraycopy(c12[i], 0, c[i], k, k);
            System.arraycopy(c21[i], 0, c[k + i], 0, k);
            System.arraycopy(c22[i], 0, c[k + i], k, k);
        }
        return c;
    }

    public static void main(String[] args) {
        int[][] a = {{1, 2}, {3, 4}};
        int[][] b = {{5, 6}, {7, 8}};
        int[][] c = multiply(a, b);
        System.out.println("Strassen Product:");
        for (int[] row : c) System.out.println("  " + Arrays.toString(row));
    }
}
