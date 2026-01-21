import java.util.*;

public class FizzBuzzCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();  
        while (t-- > 0) {
            long n = sc.nextLong(); 
            long fullBlocks = n / 15;
            long count = fullBlocks * 3;
            long start = fullBlocks * 15;
            for (long i = start; i <= n; i++) {
                if (i % 3 == i % 5) count++;  //  for eacr iteration do increase counter by one   
            }
            System.out.println(count);
        }
        sc.close();
    }
}
