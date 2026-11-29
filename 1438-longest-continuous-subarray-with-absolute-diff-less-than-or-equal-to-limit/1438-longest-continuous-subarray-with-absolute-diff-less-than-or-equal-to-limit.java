class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> minimas = new LinkedList<>();
        Deque<Integer> maximas = new LinkedList<>();
        int right = 0;
        int left = 0;
        int n = nums.length;
        int result = 0;

        while (right < n) {
            while (minimas.size() > 0 && nums[minimas.peekLast()] >= nums[right]) {
                minimas.pollLast();//8x. 2, 4, 7
            }
            while (maximas.size() > 0 && nums[maximas.peekLast()] <= nums[right]) {
                maximas.pollLast();//8x. 2, 4, 7
            }
            minimas.offerLast(right);
            maximas.offerLast(right);
            while (Math.abs(nums[minimas.peekFirst()] - nums[maximas.peekFirst()]) > limit) {
                if (minimas.peekFirst() == left)
                    minimas.removeFirst();
                if (maximas.peekFirst() == left)
                    maximas.removeFirst();
                left++;
            }
            result = Math.max(result, right - left + 1);
            right++;
        }
        return (result);
    }
    //I will use slide window technique 
    //the valid windows in my case meaning each element
    //difference absolute <= limit.
    //to kow that difference of all element in the array is less that limit we could sort it and do a diff btw max and min.
    //sort is 0(nlogn) so to optimise this we could for example maintains the max of the arra somewhere and also the min somewhere. and everytime make a diff
    // it is means also make sure to delete it when the widow move to keep the windows.
    //because we also need to maintain the maxima minima it could be intersting to use monotonic non decreasing and non increasing


}