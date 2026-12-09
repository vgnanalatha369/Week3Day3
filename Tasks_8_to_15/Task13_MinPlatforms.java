import java.util.Arrays;

public class Task13_MinPlatforms {

    // Approach A: at every arrival time count how many trains are at the station.
    // A train j is present at time t = arr[i] if arr[j] <= t <= dep[j].  O(N^2) time, O(1) space.
    static int bruteForce(int[] arr, int[] dep) {
        int best = 0;
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[j] <= arr[i] && dep[j] >= arr[i]) count++;
            }
            best = Math.max(best, count);
        }
        return best;
    }

    // Approach B: sort both arrays and merge them with two pointers.  O(N log N) time.
    // Sorts the given arrays in place (pass copies if the originals must be kept).
    static int optimized(int[] arr, int[] dep) {
        Arrays.sort(arr);
        Arrays.sort(dep);
        int n = arr.length;
        int i = 0, j = 0, platforms = 0, best = 0;
        while (i < n) {
            if (arr[i] <= dep[j]) {      // next event is an arrival (a tie counts as an arrival: no free platform yet)
                platforms++;
                i++;
                best = Math.max(best, platforms);
            } else {                     // next event is a departure
                platforms--;
                j++;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int[] arr = {900, 940, 950, 1100, 1500, 1800};
        int[] dep = {910, 1200, 1120, 1130, 1900, 2000};
        System.out.println("Arrival:   " + Arrays.toString(arr));
        System.out.println("Departure: " + Arrays.toString(dep));
        System.out.println("Brute force: Minimum Platforms Required: " + bruteForce(arr, dep));
        System.out.println("Optimized:   Minimum Platforms Required: " + optimized(arr.clone(), dep.clone()));
    }
}
