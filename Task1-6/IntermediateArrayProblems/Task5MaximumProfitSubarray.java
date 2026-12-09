public class Task5MaximumProfitSubarray {
    public static void main(String[] args) {
        int[] values = {-5, 2, 3, -1, 4, -8, 6};

        System.out.println("Brute Force:");
        maximumSubarrayBrute(values);

        System.out.println("Optimized - Kadane's Algorithm:");
        maximumSubarrayKadane(values);

        System.out.println("Input array: 4N bytes.");
        System.out.println("Both approaches use O(1) auxiliary space; they store only sums and indices.");
    }

    static void maximumSubarrayBrute(int[] a) {
        if (a.length == 0) { System.out.println("Array is empty"); return; }
        long max = Long.MIN_VALUE;
        int bestStart = 0, bestEnd = 0;

        for (int start = 0; start < a.length; start++) {
            long sum = 0;
            for (int end = start; end < a.length; end++) {
                sum += a[end];
                if (sum > max) { max = sum; bestStart = start; bestEnd = end; }
            }
        }
        printResult(a, max, bestStart, bestEnd);
    }

    static void maximumSubarrayKadane(int[] a) {
        if (a.length == 0) { System.out.println("Array is empty"); return; }
        long current = a[0], max = a[0];
        int currentStart = 0, bestStart = 0, bestEnd = 0;

        for (int i = 1; i < a.length; i++) {
            if (a[i] > current + a[i]) { current = a[i]; currentStart = i; }
            else current += a[i];

            if (current > max) { max = current; bestStart = currentStart; bestEnd = i; }
        }
        printResult(a, max, bestStart, bestEnd);
    }

    static void printResult(int[] a, long sum, int start, int end) {
        System.out.println("Maximum Profit: " + sum);
        System.out.print("Subarray: [");
        for (int i = start; i <= end; i++) {
            System.out.print(a[i]);
            if (i < end) System.out.print(", ");
        }
        System.out.println("]");
    }
}
