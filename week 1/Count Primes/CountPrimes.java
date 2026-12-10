import java.util.Scanner;
class CountPrimes{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), count = 0;

        for (int i = 2; i < n; i++) {
            boolean p = true;
            for (int j = 2; j < i; j++)
                if (i % j == 0) p = false;
            if (p) count++;
        }
        System.out.println(count);
        sc.close();
    }
}