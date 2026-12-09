import java.util.HashSet;

public class PairWithGivenSum {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;

        HashSet<Integer> seen = new HashSet<>();
        boolean found = false;

        for (int num : arr) {
            int needed = target - num;

            if (seen.contains(needed)) {
                System.out.println("Pair: " + needed + ", " + num);
                found = true;
                break;
            }

            seen.add(num);
        }

        if (!found) {
            System.out.println("No pair found");
        }
    }
}
