class Solution {
    public long maxTotalValue(int[] nums, int k) {
        int maxVal = Integer.MIN_VALUE;
        int minVal = Integer.MAX_VALUE;

        for (int a : nums) {
            if (a > maxVal) {
                maxVal = a;
            }
            if (a < minVal) {
                minVal = a;
            }
        }

        long bestValue = (long) maxVal - minVal;
        return bestValue * k;
    }
}
