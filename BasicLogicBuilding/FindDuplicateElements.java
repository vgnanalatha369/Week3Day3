package BasicLogicBuilding;

public class FindDuplicateElements {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40, 10, 50, 30};
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            boolean alreadyPrinted = false;

            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        System.out.print(arr[i] + " ");
                        found = true;
                        break;
                    }
                }
            }
        }

        if (!found) {
            System.out.println("No duplicates found");
        }
    }
}