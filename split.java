import java.util.*;
public class split {  
    static long solve(int n, int k, int[] arr) {
        int[] freq = new int[n + 1];
        int i = 1;
        while (i <= n) {
            freq[arr[i]]++;
            i++;   
        }
        int[] need = new int[n + 1];
        i = 1;
        while (i <= n) {   
            if (freq[i] > 0) {
                if (freq[i] % k != 0) {
                    return 0;
                }
                need[i] = freq[i] / k;
            }
            i++;
        }
        int[] cur = new int[n + 1];
        long res = 0;
        int left = 1, right = 1;
        while (right <= n) {
            cur[arr[right]]++;
            while (cur[arr[right]] > need[arr[right]]) {   
                cur[arr[left]]--;
                left++;
            }
            res += (right - left + 1L);
            right++; 
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] arr = new int[n + 1];
            int i = 1;
            while (i <= n) {
                arr[i] = sc.nextInt();
                i++;
            }
            System.out.println(solve(n, k, arr));
        }
    }
}
