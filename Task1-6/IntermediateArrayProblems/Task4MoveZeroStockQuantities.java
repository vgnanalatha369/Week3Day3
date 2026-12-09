import java.util.Arrays;

public class Task4MoveZeroStockQuantities {
    public static void main(String[] args) {
        int[] quantities = {0, 15, 0, 25, 40, 0, 10};

        System.out.println("Brute Force - Second Array:");
        moveUsingSecondArray(quantities);

        System.out.println("Optimized - In Place:");
        int[] copy = quantities.clone();
        moveInPlace(copy);
        System.out.println(Arrays.toString(copy));

        System.out.println("Input array: 4N bytes.");
        System.out.println("Brute force additional array: 4N bytes.");
        System.out.println("Optimized additional space: O(1).");
    }

    static void moveUsingSecondArray(int[] a) {
        int[] result = new int[a.length];
        int index = 0;
        for (int value : a) if (value != 0) result[index++] = value;
        System.out.println(Arrays.toString(result));
    }

    static void moveInPlace(int[] a) {
        int index = 0;
        for (int value : a) if (value != 0) a[index++] = value;
        while (index < a.length) a[index++] = 0;
    }
}
