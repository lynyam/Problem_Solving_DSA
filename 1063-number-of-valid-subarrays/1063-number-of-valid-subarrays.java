class Solution {
    public int validSubarrays(int[] nums) {
        int n = nums.length;
        int left = 0;
        int right = 0;
        int ans = 0;

        while (left < n) {
            int leftMost = nums[left];
            right = left;
            while(right < n) {
                if (leftMost > nums[right]) {
                    break;
                }
                right++;
            }
            ans += right - left;
            left++;
        }
        return ans;
        
    }
}
/*
 1 4 2 5 3
 1
  1 4 2 5 3  => 5
 4
  4 => 1 
 2
  2 5 3 => 3
 5
  5 => 1
 3
   3 => 1
*/