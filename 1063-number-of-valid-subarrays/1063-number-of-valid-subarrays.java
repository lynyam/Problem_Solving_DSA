class Solution {
    public int validSubarrays(int[] nums) {
        Stack<Integer> mono = new Stack<>();
        int i = 0;
        int n = nums.length;
        int answer = 0;

        while (i < n) {
            while (!mono.empty() && nums[mono.peek()] > nums[i]) {
                mono.pop();
                answer -= (n - i);
            }
            mono.push(i);
            answer += n - i;
            i++;
        }
        return answer;
    }
}