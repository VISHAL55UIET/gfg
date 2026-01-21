import java.util.*;
public class amazon {
  public static  int  solve(int[] prices,int k,int d){
         int max =  Arrays.stream(prices).max().getAsInt();
         int min =  Arrays.stream(prices).min().getAsInt();
         int diff = max-min;
         if(diff<d) return 0;
         int need = diff-(d-1);
         return (need+2*k-1)/(2*k);
  }
  public static void main(String[] args) {
    int []prices = {4,10,15};
    int k = 3;
    int d = 5;
    System.out.println(solve(prices,k,d));
  }
}
