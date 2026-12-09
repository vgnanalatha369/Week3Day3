package BasicLogicBuilding;

public class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr = {10, 25, 5, 40, 30, 40};

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        boolean found = false;

        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
                found = true;
            } else if (num < largest && num > secondLargest) {
                secondLargest = num;
            }
        }

        if (found && secondLargest != Integer.MIN_VALUE) {
            System.out.println("Second Largest: " + secondLargest);
        } else {
            System.out.println("Second largest distinct element does not exist");
        }
    }
}