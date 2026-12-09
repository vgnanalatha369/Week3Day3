import java.util.Arrays;

public class Task08_StockProfit {

    // Returns {profit, buyPrice, sellPrice}. Profit 0 means no profitable trade.
    // Approach A: try every (buy, sell) pair with buy index < sell index.  O(N^2) time, O(1) space.
    static int[] bruteForce(int[] p) {
        int best = 0, buy = -1, sell = -1;
        for (int i = 0; i < p.length; i++) {
            for (int j = i + 1; j < p.length; j++) {
                if (p[j] - p[i] > best) {
                    best = p[j] - p[i];
                    buy = p[i];
                    sell = p[j];
                }
            }
        }
        return new int[]{best, buy, sell};
    }

    // Approach B: one pass, remember the cheapest price seen so far.  O(N) time, O(1) space.
    static int[] optimized(int[] p) {
        if (p.length < 2) return new int[]{0, -1, -1};
        int minPrice = p[0];
        int best = 0, buy = -1, sell = -1;
        for (int i = 1; i < p.length; i++) {
            if (p[i] - minPrice > best) {
                best = p[i] - minPrice;
                buy = minPrice;
                sell = p[i];
            }
            if (p[i] < minPrice) minPrice = p[i];
        }
        return new int[]{best, buy, sell};
    }

    static void print(String label, int[] r) {
        System.out.println(label);
        System.out.println("  Maximum Profit: " + r[0]);
        if (r[0] > 0) {
            System.out.println("  Buy Price: " + r[1]);
            System.out.println("  Sell Price: " + r[2]);
        } else {
            System.out.println("  No profitable trade possible");
        }
    }

    public static void main(String[] args) {
        int[] prices = {7, 2, 5, 1, 8, 3, 9};
        System.out.println("Input: " + Arrays.toString(prices));
        print("Brute force:", bruteForce(prices));
        print("Optimized:", optimized(prices));

        int[] falling = {9, 7, 4, 1};
        System.out.println("\nEdge case (falling prices): " + Arrays.toString(falling));
        print("Optimized:", optimized(falling));
    }
}
