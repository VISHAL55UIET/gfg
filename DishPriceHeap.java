import java.util.*;

public class DishPriceHeap {
    public static String suggestPrice(int[] prices) {
        int n = prices.length;
        
        // MaxHeap for smallest 1/3rd
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        // MinHeap for largest 2/3rd
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        Arrays.sort(prices); // sorting just once, for building heaps easily
        
        // Fill heaps
        for (int i = 0; i < n; i++) {
            if (i < n / 3) {
                maxHeap.add(prices[i]); // smallest 1/3
            } else if (i >= (2 * n) / 3) {
                minHeap.add(prices[i]); // largest 1/3
            }
        }
        
        int low = maxHeap.peek();  // largest among smallest 1/3
        int high = minHeap.peek(); // smallest among largest 1/3
        
        return "Suggested Price: Between " + low + " and " + high;
    }

    public static void main(String[] args) {
        int[] prices = {10, 20, 30, 40, 50, 60};
        System.out.println(suggestPrice(prices));
    }
}
