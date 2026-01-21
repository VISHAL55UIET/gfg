import java.util.*;
public class nextGreatestLetter {
    public static char nextGreatestLetterr(char[] letters, char k) {
        int l = 0, r = letters.length - 1;
        char ans = letters[0];   // wrap around default
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (letters[mid] > k) {
                ans = letters[mid];   // possible ceil
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return ans;
    }
     public static void main(String[] args)
    {
        char letters[] = { 'A', 'r', 'z' };
        char K = 'z';
        char result = nextGreatestLetterr(letters, K);

        // Function call
        System.out.println(result);
    }
}
