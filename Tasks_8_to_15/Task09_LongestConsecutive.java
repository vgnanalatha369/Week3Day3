import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;

public class Task09_LongestConsecutive {

    private static boolean contains(int[] a, int x) {
        for (int v : a) if (v == x) return true;
        return false;
    }

    // Returns {startValue, length}.
    // Approach A: from every element keep searching (linear scan) for the next value.
    // Each search is O(N); the chain can be O(N) long, so the worst case is really O(N^3)
    // with linear search (O(N^2) if each membership check were O(1)).
    static int[] bruteForce(int[] a) {
        int bestStart = 0, bestLen = 0;
        for (int x : a) {
            int cur = x, len = 1;
            while (contains(a, cur + 1)) {
                cur++;
                len++;
            }
            if (len > bestLen) {
                bestLen = len;
                bestStart = x;
            }
        }
        return new int[]{bestStart, bestLen};
    }

    // Approach B: HashSet; only start counting at a value whose predecessor is absent.
    // Every element is visited at most twice -> O(N) average time, O(N) extra space.
    static int[] optimized(int[] a) {
        Set<Integer> set = new HashSet<>();
        for (int x : a) set.add(x);
        int bestStart = 0, bestLen = 0;
        for (int x : set) {
            if (!set.contains(x - 1)) {          // x is the start of a sequence
                int cur = x, len = 1;
                while (set.contains(cur + 1)) {
                    cur++;
                    len++;
                }
                if (len > bestLen) {
                    bestLen = len;
                    bestStart = x;
                }
            }
        }
        return new int[]{bestStart, bestLen};
    }

    static void print(String label, int[] r) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < r[1]; i++) {
            if (i > 0) sb.append(", ");
            sb.append(r[0] + i);
        }
        System.out.println(label);
        System.out.println("  Longest Consecutive Sequence: " + sb);
        System.out.println("  Length: " + r[1]);
    }

    public static void main(String[] args) {
        int[] days = {100, 4, 200, 1, 3, 2, 5};
        System.out.println("Input: " + Arrays.toString(days));
        print("Brute force:", bruteForce(days));
        print("Optimized:", optimized(days));
    }
}
