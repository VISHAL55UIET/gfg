import java.util.*;

public class GradebookSuccess {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); 
        int m = sc.nextInt();
        String[] grades = new String[n];
        
        for (int i = 0; i < n; i++) {
            grades[i] = sc.next();
        }

        boolean[] successful = new boolean[n];

        for (int col = 0; col < m; col++) {
            int maxMark = 0;
            // find maximum in this subject
            for (int row = 0; row < n; row++) {
                maxMark = Math.max(maxMark, grades[row].charAt(col) - '0');
            }
            
            for (int row = 0; row < n; row++) {
                if (grades[row].charAt(col) - '0' == maxMark) {
                    successful[row] = true;
                }
            }
        }

        int count = 0;
        for (boolean s : successful) {
            if (s) count++;
        }

        System.out.println(count);
    }
}
