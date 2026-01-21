import java.util.*;

public class MinRemovalsToFitBudget {
    public static List<Integer> minRemovals(int[] cart_items, int budget) {
        List<Integer> result = new ArrayList<>();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        long currentSum = 0;

        for (int i = 0; i < cart_items.length; i++) {
            int price = cart_items[i];
            currentSum += price;
            maxHeap.offer(price);

            long tempSum = currentSum;
            int tempRemovals = 0;
            PriorityQueue<Integer> tempHeap = new PriorityQueue<>(maxHeap); // Clone heap

            while (tempSum > budget && !tempHeap.isEmpty()) {
                int largest = tempHeap.poll();
                tempSum -= largest;
                tempRemovals++;
            }

            result.add(tempRemovals);
        }

        return result;
    }
    public static void main(String[] args) {
        int[] cart1 = {2, 3, 7};
        int[] cart2 = {1, 2, 3, 4};

        System.out.println(minRemovals(cart1, 8)); // Output: [0, 0, 2]
        System.out.println(minRemovals(cart2, 5)); // Output: [0, 0, 1, 2]
    }
}
