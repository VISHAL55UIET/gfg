import java.util.*;

public class ThreeWaysSets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        outer:
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();

            int[] count = new int[m + 1];
            int[][] sets = new int[n][];
            boolean hasSingleElementSet = false;

            // Read sets
            for (int i = 0; i < n; i++) {
                int li = sc.nextInt();
                sets[i] = new int[li];
                for (int j = 0; j < li; j++) {
                    int num = sc.nextInt();
                    sets[i][j] = num;
                    count[num]++;
                }
                if (li == 1) hasSingleElementSet = true;
            }
            for (int i = 1; i <= m; i++) {
                if (count[i] == 0) {
                    System.out.println("NO");
                    continue outer;
                }
            }

            if (n >= 3) {
                System.out.println("YES");
                continue;
            }
            if (n == 2) {
                Set<Integer> s1 = new HashSet<>();
                Set<Integer> s2 = new HashSet<>();
                for (int x : sets[0]) s1.add(x);
                for (int x : sets[1]) s2.add(x);
                Set<Integer> union = new HashSet<>(s1);
                union.addAll(s2);
                if (union.size() < m) {
                    System.out.println("NO");
                    continue;
                }

                if (s1.size() == m || s2.size() == m) {
                    System.out.println("YES"); 
                } else {
                    System.out.println("NO"); 
                }
                continue;
            }
        }

        sc.close();
    }
}
