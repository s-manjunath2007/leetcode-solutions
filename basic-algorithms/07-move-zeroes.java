import java.util.Arrays;

class Solution {
    public void moveZeroes(int[] nums) {
        int position = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[position] = nums[i];
                position++;
            }
        }

        while (position < nums.length) {
            nums[position] = 0;
            position++;
        }
    }

    public static void main(String[] args) {
        Solution obj = new Solution();

        int[] first = {0, 1, 0, 3, 12};
        obj.moveZeroes(first);
        System.out.println(Arrays.toString(first));

        int[] second = {0, 0, 0};
        obj.moveZeroes(second);
        System.out.println(Arrays.toString(second));
    }
}
