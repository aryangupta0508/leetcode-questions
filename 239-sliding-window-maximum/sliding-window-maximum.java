class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        Deque<Integer> dq = new ArrayDeque<>();
        int[] ans = new int[nums.length - k + 1];

        for (int r = 0; r < nums.length; r++) {

            // Remove indices outside the window
            if (!dq.isEmpty() && dq.peekFirst() <= r - k) {
                dq.pollFirst();
            }

            // Remove smaller elements from the back
            while (!dq.isEmpty() && nums[dq.peekLast()] < nums[r]) {
                dq.pollLast();
            }

            dq.offerLast(r);

            // Store maximum when window is complete
            if (r >= k - 1) {
                ans[r - k + 1] = nums[dq.peekFirst()];
            }
        }

        return ans;
    }
}