import java.util.Scanner;

public class Sqrt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        double result = Math.sqrt(n);

        System.out.println(result);

        sc.close();
    }
}