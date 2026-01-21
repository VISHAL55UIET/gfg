import java.util.*;

public class TrashBags {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt(); // Number of test cases
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int c = sc.nextInt();
            
            int[] a = new int[n];
            
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            Arrays.sort(a); 
            int coins = 0;
            for (int i = 0; i < n; i++) {
                long weight = (long)a[i] << i; 
                
                if (weight > c) {
                    coins++;
                }
            }
            
            System.out.println(coins);
        }
        
        sc.close();
    }
}
