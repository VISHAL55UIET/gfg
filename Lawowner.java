import java.util.*;
public class Lawowner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            int i = 0;
            while (i < n) {
                a[i] = sc.nextLong();
                i++;
            }
            List<Long> odd = new ArrayList<>();
            long even = 0;
            i = 0;
            while (i < n) {
                long val = a[i];
                if (val % 2 == 0) {
                    even += val;
                } else {
                    odd.add(val);
                }
                i++;
            }

            int cnt = odd.size();
            long ans;

            if (cnt == 0) {
                ans = 0; 
            } else {
                Collections.sort(odd);
                long small = 0;
                int cut = cnt / 2;
                i = 0;
                while (i < cut) {
                    small += odd.get(i);
                    i++;
                }
                long total = 0;
                i = 0;
                while (i < cnt) {
                    total += odd.get(i);
                    i++;
                }
                long keep = total - small;
                ans = keep + even;
            }
            System.out.println(ans);
        }
    }
}
