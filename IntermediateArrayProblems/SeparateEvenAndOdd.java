public class SeparateEvenAndOdd {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int[] result = new int[arr.length];

        int index = 0;

        // Place even elements first, preserving their order.
        for (int num : arr) {
            if (num % 2 == 0) {
                result[index++] = num;
            }
        }

        // Place odd elements next, preserving their order.
        for (int num : arr) {
            if (num % 2 != 0) {
                result[index++] = num;
            }
        }

        System.out.print("Rearranged array: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
