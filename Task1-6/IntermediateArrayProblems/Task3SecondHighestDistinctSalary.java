public class Task3SecondHighestDistinctSalary {
    public static void main(String[] args) {
        int[] salaries = {45000, 65000, 35000, 90000, 65000, 80000};

        System.out.println("Brute Force - Bubble Sort:");
        secondBySorting(salaries);

        System.out.println("Optimized - One Traversal:");
        secondOnePass(salaries);

        System.out.println("Input array: 4N bytes.");
        System.out.println("Optimized method stores two int values (8 bytes) plus fixed-size status flags: O(1) auxiliary space.");
    }

    static void secondBySorting(int[] original) {
        int[] a = original.clone();
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t;
                }
            }
        }
        if (a.length < 2) {
            System.out.println("Second distinct salary does not exist");
            return;
        }
        int highest = a[a.length - 1];
        for (int i = a.length - 2; i >= 0; i--) {
            if (a[i] < highest) {
                System.out.println("Second Highest Salary: " + a[i]);
                return;
            }
        }
        System.out.println("Second distinct salary does not exist");
    }

    static void secondOnePass(int[] a) {
        int highest = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        boolean hasHighest = false, hasSecond = false;

        for (int value : a) {
            if (!hasHighest || value > highest) {
                if (hasHighest) { second = highest; hasSecond = true; }
                highest = value;
                hasHighest = true;
            } else if (value < highest && (!hasSecond || value > second)) {
                second = value;
                hasSecond = true;
            }
        }

        if (hasSecond) System.out.println("Second Highest Salary: " + second);
        else System.out.println("Second distinct salary does not exist");
    }
}
