import java.util.*;

public class MaxProfitableDeposit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();  
        
        while (t-- > 0) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            
            long result;
            
            if (a >= b) {
                result = a;   // return 3*b   ko return kr do 
            } else if (2 * a < b) {
                result = 0;  // 
            } else {
                result = 2 * a - b;
            }
            
            System.out.println(result);
        }
        
        sc.close();
    }
}
