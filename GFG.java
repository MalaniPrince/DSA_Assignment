import java.util.*;

public class GFG {

    public static int[] nextLargerElement(int[] arr) {

        int n = arr.length;

        int[] ans = new int[n];

        Stack<Integer> stack = new Stack<>();

        // Traverse from right to left
        for (int i = n - 1; i >= 0; i--) {

            // Remove smaller or equal elements
            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
                stack.pop();
            }

            // Find next greater element
            if (!stack.isEmpty()) {
                ans[i] = stack.peek();
            } else {
                ans[i] = -1;
            }

            // Push current element
            stack.push(arr[i]);
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] arr = { 1, 3, 2, 4 };

        int[] result = nextLargerElement(arr);

        System.out.println("Original Array: " + Arrays.toString(arr));

        System.out.println("Next Greater Elements: " + Arrays.toString(result));
    }
}
