import java.util.Arrays;

public class SmallestAndSecondSmallest {
    public static int[] findSmallestAndSecondSmallest(int[] arr) {
        // If the array has less than 2 elements, return -1
        if (arr.length < 2) {
            return new int[]{-1};
        }
        Arrays.sort(arr);

        // Loop through the sorted array and find the second smallest distinct element
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[0]) {
                return new int[]{arr[0], arr[i]};
            }
        }

        // If no second distinct element is found, return -1
        return new int[]{-1};
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 5, 6}; // Example array
        int[] result = findSmallestAndSecondSmallest(arr);

        if (result[0] == -1) {
            System.out.println(-1); // No second smallest element
        } else {
            System.out.println("Smallest: " + result[0] + ", Second Smallest: " + result[1]);
        }
    }
}
