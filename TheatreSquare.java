import java.util.Scanner;

public class TheatreSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong(), m = sc.nextLong(), a = sc.nextLong();
        long tilesAlongN = (n + a - 1) / a, tilesAlongM = (m + a - 1) / a,totalFlagstones = tilesAlongN * tilesAlongM;
        System.out.println(totalFlagstones);
        sc.close();
    }
}
