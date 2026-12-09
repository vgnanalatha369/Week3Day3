public class Task6FindMissingProductId {
    public static void main(String[] args) {
        int[] ids = {1, 2, 3, 5, 6, 7};
        int n = 7;

        System.out.println("Brute Force:");
        missingBrute(ids, n);

        System.out.println("Optimized - Sum Formula:");
        missingBySum(ids, n);

        System.out.println("Input array: 4(N-1) bytes; for this input: " + (4L * ids.length) + " bytes.");
        System.out.println("Optimized auxiliary space: O(1), using long sum variables.");
        System.out.println("long prevents overflow when N(N+1)/2 exceeds the int range.");
    }

    static void missingBrute(int[] a, int n) {
        for (int value = 1; value <= n; value++) {
            boolean found = false;
            for (int item : a) {
                if (item == value) { found = true; break; }
            }
            if (!found) { System.out.println("Missing ID: " + value); return; }
        }
        System.out.println("No missing ID found");
    }

    static void missingBySum(int[] a, int n) {
        long expected = (long) n * (n + 1) / 2;
        long actual = 0;
        for (int value : a) actual += value;
        System.out.println("Missing ID: " + (expected - actual));
    }
}
