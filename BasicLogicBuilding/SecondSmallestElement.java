package BasicLogicBuilding;

public class SecondSmallestElement {
    public static void main(String[] args) {
        int[] arr = {10, 25, 5, 40, 30, 40};

        int smallest = Integer.MAX_VALUE;
        int secondsmallest = Integer.MAX_VALUE;

        boolean found = false;

        for (int num : arr) {
            if (num < smallest) {
                secondsmallest = smallest;
                smallest = num;
                found = true;
            } else if (num > smallest && num < secondsmallest) {
                secondsmallest = num;
            }
        }

        if (found && secondsmallest != Integer.MIN_VALUE) {
            System.out.println("Second Smallest: " + secondsmallest);
        } else {
            System.out.println("Second Smallest distinct element does not exist");
        }
    }
}