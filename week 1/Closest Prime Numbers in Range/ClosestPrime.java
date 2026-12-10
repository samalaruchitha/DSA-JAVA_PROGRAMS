public class ClosestPrime {
    public static void main(String[] args) {
        int left = 10, right = 19;
        int[] ans = closestPrimes(left, right);

        System.out.println(java.util.Arrays.toString(ans));
    }

    static int[] closestPrimes(int left, int right) {
        int a = -1, b = -1, prev = -1, min = Integer.MAX_VALUE;

        for (int n = left; n <= right; n++) {
            boolean prime = n > 1;

            for (int i = 2; i * i <= n; i++)
                if (n % i == 0) prime = false;

            if (prime) {
                if (prev != -1 && n - prev < min) {
                    min = n - prev;
                    a = prev;
                    b = n;
                }
                prev = n;
            }
        }
        return new int[]{a, b};
    }
}
