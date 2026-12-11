import java.util.Arrays;

class Solution {
    public void reverseString(char[] s) {
        int left = 0, right = s.length - 1;
        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        Solution obj = new Solution();
        char[] first = {'h', 'e', 'l', 'l', 'o'};
        obj.reverseString(first);
        System.out.println(Arrays.toString(first));

        char[] second = {'a'};
        obj.reverseString(second);
        System.out.println(Arrays.toString(second));
    }
}
