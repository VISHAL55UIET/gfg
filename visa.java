import java.util.*;
public class visa {
   public static void main(String[] args) {
         String text = "this is a test test string with with some some repeating words words words";
        String[] words = text.toLowerCase().split("\\s+");
        HashMap<String,Integer>map =  new HashMap<>();
        for(String word : words){
          map.put(word,map.getOrDefault(word,0)+1);
        }
        int repeatringWordCount = 0;
        for(int val : map.values()){
          if(val>1){
            repeatringWordCount++;
          }
        }
        System.out.println("Number of repeating words: " + repeatringWordCount);
   }
}
