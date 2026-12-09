import java.util.Arrays;

public class Task12_ProductExceptSelf {

    // Approach A: for each index multiply every other element.  O(N^2) time, O(1) extra space.
    static long[] bruteForce(int[] a) {
        int n = a.length;
        long[] out = new long[n];
        for (int i = 0; i < n; i++) {
            long prod = 1;
            for (int j = 0; j < n; j++) if (j != i) prod *= a[j];
            out[i] = prod;
        }
        return out;
    }

    // Approach B: prefix products stored in the output array, then a running suffix product.
    // No division, so zeros are handled automatically.  O(N) time, O(1) extra space (excluding output).
    static long[] optimized(int[] a) {
        int n = a.length;
        long[] out = new long[n];
        out[0] = 1;
        for (int i = 1; i < n; i++) out[i] = out[i - 1] * a[i - 1];    // out[i] = product of a[0..i-1]
        long suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            out[i] *= suffix;                                         // multiply by product of a[i+1..n-1]
            suffix *= a[i];
        }
        return out;
    }

    // Same algorithm, but throws ArithmeticException instead of silently overflowing long.
    static long[] optimizedChecked(int[] a) {
        int n = a.length;
        long[] out = new long[n];
        out[0] = 1;
        for (int i = 1; i < n; i++) out[i] = Math.multiplyExact(out[i - 1], (long) a[i - 1]);
        long suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            out[i] = Math.multiplyExact(out[i], suffix);
            suffix = Math.multiplyExact(suffix, (long) a[i]);
        }
        return out;
    }

    public static void main(String[] args) {
        int[] prices = {1, 2, 3, 4};
        System.out.println("Input: " + Arrays.toString(prices));
        System.out.println("Brute force: " + Arrays.toString(bruteForce(prices)));
        System.out.println("Optimized:   " + Arrays.toString(optimized(prices)));

        int[] oneZero = {1, 0, 3, 4};
        int[] twoZeros = {0, 0, 2, 5};
        System.out.println("\nZero handling");
        System.out.println(Arrays.toString(oneZero) + " -> " + Arrays.toString(optimized(oneZero)));
        System.out.println(Arrays.toString(twoZeros) + " -> " + Arrays.toString(optimized(twoZeros)));

        System.out.println("\nOverflow discussion");
        int[] big = {100_000, 100_000, 100_000, 7};
        int intProduct = 100_000 * 100_000;                          // overflows int
        System.out.println("int:  100000 * 100000 = " + intProduct + " (wrong)");
        System.out.println("long: 100000 * 100000 = " + (100_000L * 100_000L));
        System.out.println("long result for " + Arrays.toString(big) + " -> " + Arrays.toString(optimized(big)));

        int[] huge = {2_000_000_000, 2_000_000_000, 2_000_000_000, 2_000_000_000};
        System.out.println("Silent long overflow for 4 x 2e9: " + Arrays.toString(optimized(huge)));
        try {
            optimizedChecked(huge);
        } catch (ArithmeticException e) {
            System.out.println("Checked version detects it: " + e.getMessage());
        }
    }
}
