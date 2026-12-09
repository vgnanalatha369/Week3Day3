import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class Task11_SlidingWindowMax {

    // Approach A: scan all K elements of every window.  O(N*K) time, O(1) extra space (excluding output).
    static int[] bruteForce(int[] a, int k) {
        int n = a.length;
        int[] out = new int[n - k + 1];
        for (int i = 0; i + k <= n; i++) {
            int max = a[i];
            for (int j = i + 1; j < i + k; j++) max = Math.max(max, a[j]);
            out[i] = max;
        }
        return out;
    }

    // Approach B: deque of indices whose values are in decreasing order.
    // The front is always the maximum of the current window.  O(N) time, O(K) extra space.
    static int[] optimized(int[] a, int k) {
        int n = a.length;
        int[] out = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) dq.pollFirst();       // remove expired index
            while (!dq.isEmpty() && a[dq.peekLast()] <= a[i]) dq.pollLast();    // drop smaller elements
            dq.offerLast(i);
            if (i >= k - 1) out[i - k + 1] = a[dq.peekFirst()];
        }
        return out;
    }

    public static void main(String[] args) {
        int[] times = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;
        System.out.println("Input: " + Arrays.toString(times) + ", K = " + k);
        System.out.println("Brute force: " + Arrays.toString(bruteForce(times, k)));
        System.out.println("Optimized:   " + Arrays.toString(optimized(times, k)));
    }
}
