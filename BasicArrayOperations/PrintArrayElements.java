package BasicArrayOperations;

import java.util.Scanner;

public class PrintArrayElements{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter a number:");
            numbers[i] = sc.nextInt();
            
        }

        System.out.println("Printing Array elements:");
        for (int i = 0; i < n; i++) {
            System.out.print(numbers[i]+" ");
            
        }


    }
}