import java.util.Arrays;

public class Task10_ArrayRotation {

    // Approach A: rotate right by one position, repeated K times.  O(N*K) time, O(1) space.
    static void bruteForce(int[] a, int k) {
        int n = a.length;
        if (n == 0) return;
        k %= n;                                   // normalize K
        for (int r = 0; r < k; r++) {
            int last = a[n - 1];
            for (int i = n - 1; i > 0; i--) a[i] = a[i - 1];
            a[0] = last;
        }
    }

    // Approach B: reversal algorithm.  O(N) time, O(1) space.
    static void optimized(int[] a, int k) {
        int n = a.length;
        if (n == 0) return;
        k %= n;                                   // normalize K
        if (k == 0) return;
        reverse(a, 0, n - 1);                     // whole array
        reverse(a, 0, k - 1);                     // first K elements
        reverse(a, k, n - 1);                     // remaining elements
    }

    private static void reverse(int[] a, int l, int r) {
        while (l < r) {
            int tmp = a[l];                       // the 4-byte temporary swap variable
            a[l++] = a[r];
            a[r--] = tmp;
        }
    }

    public static void main(String[] args) {
        int[] base = {10, 20, 30, 40, 50};
        int k = 2;
        System.out.println("Input: " + Arrays.toString(base) + ", K = " + k);

        int[] a = base.clone();
        bruteForce(a, k);
        System.out.println("Brute force: " + Arrays.toString(a));

        int[] b = base.clone();
        optimized(b, k);
        System.out.println("Optimized:   " + Arrays.toString(b));

        int[] c = base.clone();
        optimized(c, 7);                          // 7 % 5 = 2
        System.out.println("Optimized, K = 7 (7 % 5 = 2): " + Arrays.toString(c));
    }
}
