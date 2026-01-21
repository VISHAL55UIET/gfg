import java.util.*;

public class BalancedSubsequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            Map<Integer, Integer> freq = new HashMap<>();
            for (int x : a) {
                freq.put(x, freq.getOrDefault(x, 0) + 1);
            }
            int maxFreq = Collections.max(freq.values());
            int ans = 1;
            for (int f = 1; f <= maxFreq; f++) {
                int cnt = 0;
                for (int c : freq.values()) {
                    if (c >= f) cnt++;
                }
                ans = Math.max(ans, cnt * f);
            }

            System.out.println(ans);
        }
    }
}
