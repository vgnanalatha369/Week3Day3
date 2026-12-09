import java.util.Arrays;

public class Task14_MergeSortedArrays {

    // Approach A: concatenate and sort.  O((N+M) log(N+M)) time, O(N+M) space for the result.
    static int[] bruteForce(int[] a, int[] b) {
        int[] out = new int[a.length + b.length];
        System.arraycopy(a, 0, out, 0, a.length);
        System.arraycopy(b, 0, out, a.length, b.length);
        Arrays.sort(out);
        return out;
    }

    // Approach B: two pointers, always take the smaller front element.  O(N+M) time.
    static int[] optimized(int[] a, int[] b) {
        int[] out = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            out[k++] = (a[i] <= b[j]) ? a[i++] : b[j++];
        }
        while (i < a.length) out[k++] = a[i++];
        while (j < b.length) out[k++] = b[j++];
        return out;
    }

    public static void main(String[] args) {
        int[] a = {10, 20, 30, 50};
        int[] b = {15, 25, 35, 40};
        System.out.println("A = " + Arrays.toString(a));
        System.out.println("B = " + Arrays.toString(b));
        System.out.println("Brute force: " + Arrays.toString(bruteForce(a, b)));
        System.out.println("Optimized:   " + Arrays.toString(optimized(a, b)));
    }
}
