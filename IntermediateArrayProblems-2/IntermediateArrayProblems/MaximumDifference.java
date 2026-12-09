public class MaximumDifference {
    public static void main(String[] args) {
        int[] arr = {7, 1, 5, 3, 6, 4};

        if (arr.length < 2) {
            System.out.println("No valid pair exists");
            return;
        }

        int minSoFar = arr[0];
        int maxDifference = Integer.MIN_VALUE;
        boolean found = false;

        for (int i = 1; i < arr.length; i++) {
            int difference = arr[i] - minSoFar;

            if (difference > maxDifference) {
                maxDifference = difference;
            }

            if (arr[i] > minSoFar) {
                found = true;
            }

            if (arr[i] < minSoFar) {
                minSoFar = arr[i];
            }
        }

        if (found) {
            System.out.println("Maximum difference: " + maxDifference);
        } else {
            System.out.println("No larger element appears after a smaller element");
        }
    }
}
