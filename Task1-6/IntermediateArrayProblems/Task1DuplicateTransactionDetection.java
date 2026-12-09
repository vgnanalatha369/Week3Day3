import java.util.HashSet;
import java.util.Set;

public class Task1DuplicateTransactionDetection {
    public static void main(String[] args) {
        int[] ids = {101, 205, 301, 205, 405, 101, 501};

        System.out.println("Brute Force:");
        duplicatesBrute(ids);

        System.out.println("Optimized HashSet:");
        duplicatesHashSet(ids);

        int n = 10000;
        long bytes = 4L * n;
        System.out.println("Input array for N=10000: " + bytes + " bytes (" + bytes / 1024.0 + " KiB)");
        System.out.println("HashSet additional memory: O(N); exact bytes depend on JVM overhead.");
    }

    static void duplicatesBrute(int[] a) {
        boolean found = false;
        for (int i = 0; i < a.length; i++) {
            boolean earlier = false;
            for (int k = 0; k < i; k++) {
                if (a[k] == a[i]) { earlier = true; break; }
            }
            if (earlier) continue;

            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    System.out.print(a[i] + " ");
                    found = true;
                    break;
                }
            }
        }
        if (!found) System.out.println("No duplicates");
        else System.out.println();
    }

    static void duplicatesHashSet(int[] a) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> printed = new HashSet<>();
        boolean found = false;
        for (int id : a) {
            if (!seen.add(id) && printed.add(id)) {
                System.out.print(id + " ");
                found = true;
            }
        }
        if (!found) System.out.println("No duplicates");
        else System.out.println();
    }
}
