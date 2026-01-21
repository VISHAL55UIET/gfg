import java.util.*;

public class AverageDigitSum {
    // Function to compute gcd
    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
    static int sumOfDigits(int num, int base) {
        int sum = 0;
        while (num > 0) {
            sum += num % base;
            num /= base;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();

        int totalSum = 0;
        for (int base = 2; base <= A - 1; base++) {
            totalSum += sumOfDigits(A, base);
        }

        int numerator = totalSum;
        int denominator = A - 2;

        int g = gcd(numerator, denominator);
        numerator /= g;
        denominator /= g;

        System.out.println(numerator + "/" + denominator);
        sc.close();
    }
}
