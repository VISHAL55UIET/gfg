import java.util.*;

public class AliceBobArrayGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n + 1];
            for (int i = 1; i <= n; i++) {
                a[i] = sc.nextLong();
            }
            long altSum = 0;
            for (int i = 1; i <= n; i++) {
                if (i % 2 == 1) altSum += a[i];
                else altSum -= a[i];
            }
            long answer = altSum; 
            for (int l = 1; l <= n; l++) {
                for (int r = l + 1; r <= n; r++) {
                    if ((l % 2) != (r % 2)) { 
                        long delta;
                        if (l % 2 == 1) {
                            delta = 2 * (a[r] - a[l]);
                        } else {
                            delta = 2 * (a[l] - a[r]);
                        }
                        long candidate = altSum + delta + (r - l);
                        answer = Math.max(answer, candidate);
                    }
                }
            }

            System.out.println(answer);
        }
        sc.close();
    }
}
