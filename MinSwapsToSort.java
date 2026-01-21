import java.util.*;

public class MinSwapsToSort {
    public static int minSwapsToSort(int[] arr) {
        int n = arr.length;
        
        // store value + original index
        Pair[] pos = new Pair[n];
        for (int i = 0; i < n; i++) {
            pos[i] = new Pair(arr[i], i);
        }

        // sort by value
        Arrays.sort(pos, (a, b) -> a.value - b.value);

        boolean[] visited = new boolean[n];     //  booolean array ko   araayy ko  define kr lom   atse score of ths
        int swaps = 0;

        for (int i = 0; i < n; i++) {
            // already visited or already in correct position
            if (visited[i] || pos[i].index == i) continue;

            int cycleSize = 0;
            int j = i;

            while (!visited[j]) {
                visited[j] = true;
                j = pos[j].index;
                cycleSize++;
            }

            if (cycleSize > 1) swaps += (cycleSize - 1);
        }

        return swaps;
    }

    // helper class for value + original index
    static class Pair {
        int value, index;
        Pair(int v, int i) {
            value = v;
            index = i;
        }
    }

    // test
    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 1};
        System.out.println("Minimum swaps to sort: " + minSwapsToSort(arr)); // 2
    }
}
