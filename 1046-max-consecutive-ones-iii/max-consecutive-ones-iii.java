
class Solution {
    public int longestOnes(int[] nums, int k) {

        int count = 0;
        int l = 0;
        int maxLen = 0;

        for (int r = 0; r < nums.length; r++) {

            if (nums[r] == 0) {
                count++;
            }

            while (count > k) {
                if (nums[l] == 0) {
                    count--;
                }
                l++;
            }

            int len = r - l + 1;
            maxLen = Math.max(maxLen, len);
        }

        return maxLen;
    }
}
