public class eArray {
  public static int countEvenLenSubArray(int []arr){
    int n =  arr.length;
    int totalSubArray =  n*(n+1)/2;
    int total_odd = 0;
    int count_odd = 0;
    for(int i = 0;i<n;i++){
      if(arr[i]%2==0){
        count_odd=0; 
      } else{
        count_odd++;
        total_odd+=count_odd;
      }
    }
    return totalSubArray- total_odd;
  }
  public static void main(String[] args) {
    int []arr =  {7,5,4,9};
    System.out.println(countEvenLenSubArray(arr));
  }
}
