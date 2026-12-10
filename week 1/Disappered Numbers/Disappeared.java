import java.util.Scanner;

public class Disappeared  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];
        boolean[] found = new boolean[n + 1];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
            found[nums[i]] = true;
        }

        for (int i = 1; i <= n; i++) {
            if (!found[i]) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}