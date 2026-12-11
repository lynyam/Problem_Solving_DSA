class Solution {
    public long subArrayRanges(int[] nums) {
        int i, j, min, max;
        int n = nums.length;
        long sum = 0;
        i = 0;

        while (i < n) {
            j = i + 1;
            min = max = nums[i];
            while (j < n) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                sum += max - min;
                j++;
            }
            i++;
        }
        return sum;
    }
}