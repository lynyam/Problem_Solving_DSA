class Solution {
    public long subArrayRanges(int[] nums) {
        Stack<int[]> stack = new Stack<>();
        int n = nums.length;
        int i = 0;
        long sumMin = 0;
        long sumMax = 0;
        long sum = 0;
        long result = 0;

        while (i < n) {
            int count = 1;
            while (!stack.empty() && nums[stack.peek()[0]] > nums[i]) {
                int[] popVal = stack.pop();
                count += popVal[1];
                sumMin -= ((long)nums[popVal[0]] * popVal[1]);
            }
            stack.push(new int[]{i, count});
            sumMin += ((long)nums[i] * count);
            sum += sumMin;
            i++;
        }
        stack.clear();
        i = 0;
        while (i < n) {
            int count = 1;
            while (!stack.empty() && nums[stack.peek()[0]] < nums[i]) {
                int[] popVal = stack.pop();
                count += popVal[1];
                sumMax -= ((long)nums[popVal[0]] * popVal[1]);
            }
            stack.push(new int[]{i, count});
            sumMax += ((long)nums[i] * count);
            result += sumMax;
            i++;
        }
        return result - sum;
    }
}