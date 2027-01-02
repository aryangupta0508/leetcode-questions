
class Solution {
    public int minDays(int[] bloomDay, int m, int k) {

        // Edge case: Not enough flowers
        if ((long) m * k > bloomDay.length) {
            return -1;
        }

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        // Find minimum and maximum bloom days
        for (int day : bloomDay) {
            low = Math.min(low, day);
            high = Math.max(high, day);
        }

        // Binary Search
        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canMake(bloomDay, m, k, mid)) {
                high = mid - 1;
            } 
            else {
                low = mid + 1;
            }
        }

        return low;
    }

    // Checks whether m bouquets can be made in given days
    private boolean canMake(int[] bloomDay, int m, int k, int days) {

        int bouquets = 0;
        int flowers = 0;

        for (int day : bloomDay) {

            if (day <= days) {
                flowers++;

                if (flowers == k) {
                    bouquets++;
                    flowers = 0;
                }
            } 
            else {
                flowers = 0;
            }
        }

        return bouquets >= m;
    }
}
