import java.util.*;

public class OlympiadTraining {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n+1 ];
            int[] b = new int[n+1];
            for (int i = 1; i <= n; i++) a[i] = sc.nextInt();
            for (int i = 1; i <= n; i++) b[i] = sc.nextInt();
            int[] dp = new int[n + 2]; 
            Arrays.fill(dp, Integer.MIN_VALUE);
            dp[n + 1] = 0; 
            for (int i = n; i >= 1; i--) {
                dp[i] = dp[i + 1];
                if (i < n) {
                    dp[i] = Math.max(dp[i], a[i] - b[i + 1] + dp[i + 1]);
                } else {
                    dp[i] = Math.max(dp[i], a[i]);
                }
            }
            System.out.println(dp[1]);
        }
    }
}
