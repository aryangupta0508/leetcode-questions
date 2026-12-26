
class Solution {
    public int maxAbsoluteSum(int[] nums) {

        int Lsum = 0;
        int currsum = 0;

        int Msum = 0;
        int minsum = 0;

        for(int i = 0; i < nums.length; i++) {

           
            currsum += nums[i];
            Lsum = Math.max(Lsum, currsum);

            if(currsum < 0) {
                currsum = 0;
            }

            minsum += nums[i];
            Msum = Math.min(Msum, minsum);

            if(minsum > 0) {
                minsum = 0;
            }
        }

        return Math.max(Lsum, Math.abs(Msum));
    }
}
