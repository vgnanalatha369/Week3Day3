import java.util.Arrays;

public class Task15_TrappingRainwater {

    // Approach A: for every bar find the tallest bar on its left and right.
    // water[i] = min(leftMax, rightMax) - height[i].  O(N^2) time, O(1) space.
    static int bruteForce(int[] h) {
        int total = 0;
        for (int i = 0; i < h.length; i++) {
            int leftMax = 0, rightMax = 0;
            for (int j = 0; j <= i; j++) leftMax = Math.max(leftMax, h[j]);
            for (int j = i; j < h.length; j++) rightMax = Math.max(rightMax, h[j]);
            total += Math.min(leftMax, rightMax) - h[i];
        }
        return total;
    }

    // Approach B: two pointers, always process the side with the smaller running maximum,
    // because that side's water level is already decided by its own maximum.  O(N) time, O(1) space.
    static int optimized(int[] h) {
        int l = 0, r = h.length - 1;
        int leftMax = 0, rightMax = 0, total = 0;
        while (l < r) {
            if (h[l] < h[r]) {
                if (h[l] >= leftMax) leftMax = h[l];
                else total += leftMax - h[l];
                l++;
            } else {
                if (h[r] >= rightMax) rightMax = h[r];
                else total += rightMax - h[r];
                r--;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        int[] heights = {4, 2, 0, 3, 2, 5};
        System.out.println("Input: " + Arrays.toString(heights));
        System.out.println("Brute force: Trapped Water: " + bruteForce(heights) + " Units");
        System.out.println("Optimized:   Trapped Water: " + optimized(heights) + " Units");
    }
}
