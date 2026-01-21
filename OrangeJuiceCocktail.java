import java.util.Scanner;

public class OrangeJuiceCocktail {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();  
        double sum = 0;
        for (int i = 0; i <= n; i++) {
            int pi = scanner.nextInt(); 
            sum += pi;
        }  
        double result = sum / n; // sum/ n in the last of the term  ko return kr du  
        System.out.printf("%.12f\n", result); // ans value ko return kr do last me 
     }
}
 