public class Leet26 {
    public static void main(String[] args) {
        int nums[] = { 1, 1, 2, 2, 3, 3, 3, 4 };
        int t = nums[0];
        int k = 1;

        for (int i = 1; i < nums.length; i++) {

            if (t != nums[i]) {
                t = nums[i];
                nums[k] = t;
                k++;
            }
        }

        for (int i = 0; i < k; i++) {
            System.out.println(nums[i]);
        }

    }

}