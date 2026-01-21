import java.util.*;

public class SortBinaryString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            int cnt0 = 0;
            for (char c : s.toCharArray()) {
                if (c == '0') cnt0++;
            }
            int misplaced = 0;
            for (int i = 0; i < cnt0; i++) {
                if (s.charAt(i) == '1') misplaced++;
            }
            
            System.out.println(misplaced);
        }
        sc.close();
    }
}
