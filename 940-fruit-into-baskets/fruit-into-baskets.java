class Solution {
    public int totalFruit(int[] fruits) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int l = 0;
        int max = 0;

        for (int r = 0; r < fruits.length; r++) {

            // Add fruit to map
            map.put(fruits[r], map.getOrDefault(fruits[r], 0) + 1);

            // Shrink window if more than 2 types
            while (map.size() > 2) {

                map.put(fruits[l], map.get(fruits[l]) - 1);

                if (map.get(fruits[l]) == 0) {
                    map.remove(fruits[l]);
                }

                l++;
            }

            // Update maximum window length
            max = Math.max(max, r - l + 1);
        }

        return max;
    }
}