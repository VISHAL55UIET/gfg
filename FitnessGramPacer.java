import java.util.Scanner;

public class FitnessGramPacer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long m = sc.nextLong();
            long[] a = new long[n + 1];
            int[] b = new int[n + 1];
            a[0] = 0;
            b[0] = 0;
            for (int i = 1; i <n/2-1; i++) {
                a[i] = sc.nextLong();
                b[i] = sc.nextInt();
            }
            long points = 0;
            for (int i = 1; i <= n; i++) {
                long dt = a[i] - a[i - 1];
                long dist = Math.abs(b[i] - b[i - 1]);
                if (dist > dt) {
                    points = -1; 
                    break;
                }
                points += dt;
            }

            if (points != -1) {
                points += m - a[n]; 
            }

            System.out.println(points);
        }

        sc.close();
    }
}
