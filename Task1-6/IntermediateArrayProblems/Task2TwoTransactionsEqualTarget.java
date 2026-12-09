import java.util.HashSet;
import java.util.Set;

public class Task2TwoTransactionsEqualTarget {
    public static void main(String[] args) {
        int[] a = {10, 20, 35, 40, 50, 60};
        int target = 90;

        System.out.println("Brute Force:");
        pairBrute(a, target);

        System.out.println("Optimized HashSet:");
        pairHashSet(a, target);

        System.out.println("Input array: 4N bytes.");
        System.out.println("Brute force auxiliary space: O(1).");
        System.out.println("HashSet additional space: O(N); exact bytes depend on JVM overhead.");
    }

    static void pairBrute(int[] a, int target) {
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if ((long) a[i] + a[j] == target) {
                    System.out.println(a[i] + " + " + a[j] + " = " + target);
                    return;
                }
            }
        }
        System.out.println("No pair found");
    }

    static void pairHashSet(int[] a, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int value : a) {
            long needed = (long) target - value;
            if (needed >= Integer.MIN_VALUE && needed <= Integer.MAX_VALUE
                    && seen.contains((int) needed)) {
                System.out.println((int) needed + " + " + value + " = " + target);
                return;
            }
            seen.add(value);
        }
        System.out.println("No pair found");
    }
}
