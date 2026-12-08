class Solution {
    public int validSubarrays(int[] nums) {
        Stack<Integer> mono = new Stack<>();
        int i = 0;
        int n = nums.length;
        int answer = 0;

        while (i < n) {
            while (!mono.empty() && nums[mono.peek()] > nums[i]) {
                answer += i - mono.pop();
            }
            mono.push(i);
            i++;
        }
        while (!mono.empty()) {
            answer += n - mono.pop();
        }
        return answer;
    }
}