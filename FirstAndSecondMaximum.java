import java.util.Arrays;

public class FirstAndSecondMaximum {
    public static int[] findFirstAndSecondMaximum(int[] arr) {
        if (arr.length < 2) {
            return new int[]{-1};
        }
        Arrays.sort(arr);
        //last of the loop
        // Loop through the sorted array in reverse order to find the second distinct maximum element
        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] != arr[arr.length - 1]) {
                return new int[]{arr[arr.length - 1], arr[i]};
            }
        }                //  no element found 
        return new int[]{-1};
    }

    public static void main(String[] args) {
        int[] arr = {12, 13, 1, 10, 34, 1}; // Example array
        int[] result = findFirstAndSecondMaximum(arr);

        if (result[0] == -1) {
            System.out.println(-1); // No second maximum element
        } else {
            System.out.println("First Maximum: " + result[0] + ", Second Maximum: " + result[1]);
        }
    }
}
   