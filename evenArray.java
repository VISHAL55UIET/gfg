import java.util.*;
public class evenArray {
  public static int  evenLengthSubaray(int []arr){
    int n =  arr.length;
    int count = 0;
    for(int i = 0;i<n;i++){
      int product = 1;
      for(int j = i;j<n;j++){
        product*=arr[j];
       if(product%2==0) count++;
       
      }
    }
    return count;
  }
  public static void main(String[] args) {
    int []arr = {7,5,4,9};
    System.out.println(evenLengthSubaray(arr));
  }
}
