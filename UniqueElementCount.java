import java.util.HashMap;
import java.util.Map;

public class UniqueElementCount {
    public static void main(String[] args) {
        // Example input array
        int[] inputArray = {2, 3, 2, 5, 6, 3, 7,3};

        // Create a HashMap to store the frequency of each element
        Map<Integer, Integer> map = new HashMap<>();
         //HashSet ka bhi use kr skte hai  
        // Populate the map with the frequency of each element
        for (int num : inputArray) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Count the unique elements by checking how many elements have a frequency of 1
        int uniqueCount = 0;
        for (int count : map.values()) {
            if (count == 1) {
                uniqueCount++;
            }
        }

        // Print the result
        System.out.println("Number of unique elements: " + uniqueCount);
    }
}


/*
   Set<Integer> uniqueSet = new HashSet<>();
        
        // Add each element from the array to the HashSet
        for (int num : inputArray) {
            uniqueSet.add(num);
        }
 */