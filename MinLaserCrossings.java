import java.util.Scanner;

public class MinLaserCrossings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            long x = sc.nextLong();
            long y = sc.nextLong();
            for (int i = 0; i < n; i++) sc.nextLong();
            for (int i = 0; i < m; i++) sc.nextLong();
            System.out.println(n + m);
        }
        sc.close();
    }
}
