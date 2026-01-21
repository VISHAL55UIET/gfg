import java.util.Scanner;

public class PerfectMelody {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); 
       //  int t =  sc.nextInt();
        for (int test = 0; test < t; test++) {
            int n = sc.nextInt(); // number of notes
            int[] notes = new int[n];
            for (int i = 0; i < n; i++) {
                notes[i] = sc.nextInt();
            }

            boolean perfect = true;
            for (int i = 0; i < n - 1; i++) {
                int interval = Math.abs(notes[i] - notes[i + 1]);
                if (interval != 5 && interval != 7) {
                    perfect = false;
                    break;
                }
            }

            System.out.println(perfect ? "YES" : "NO");
        }

        sc.close(); 
    }
}
