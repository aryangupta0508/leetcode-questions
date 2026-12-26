class Solution {
    public int maxSubarraySumCircular(int[] nums) {

        int Lsum = Integer.MIN_VALUE;
        int currSum = 0;
        int totalsum = 0;
        int minsum = Integer.MAX_VALUE;
        int currMin = 0;

        for(int i = 0; i < nums.length; i++) {

            currSum += nums[i];
            totalsum += nums[i];
            currMin += nums[i];

            // Maximum Kadane
            Lsum = Math.max(Lsum, currSum);

            if(currSum < 0) {
                currSum = 0;
            }

            // Minimum Kadane
            minsum = Math.min(minsum, currMin);

            if(currMin > 0) {
                currMin = 0;
            }
        }

        // All elements are negative
        if(Lsum < 0) {
            return Lsum;
        }

        return Math.max(Lsum, totalsum - minsum);
    }
}