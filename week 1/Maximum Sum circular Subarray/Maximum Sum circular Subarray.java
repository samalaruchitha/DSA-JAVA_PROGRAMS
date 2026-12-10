
import java.util.Scanner;

public class MaximumSumCircularSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        int totalSum = 0;
        int maxSum = arr[0];
        int minSum = arr[0];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            totalSum += arr[i];
        }

        int currentMax = 0;
        int currentMin = 0;
        maxSum = Integer.MIN_VALUE;
        minSum = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            currentMax = Math.max(arr[i], currentMax + arr[i]);
            maxSum = Math.max(maxSum, currentMax);

            currentMin = Math.min(arr[i], currentMin + arr[i]);
            minSum = Math.min(minSum, currentMin);
        }

        if (maxSum < 0) {
            System.out.println(maxSum);
        } else {
            System.out.println(Math.max(maxSum, totalSum - minSum));
        }

        sc.close();
    }
}
