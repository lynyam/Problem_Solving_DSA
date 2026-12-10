class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        Stack<Integer> mono = new Stack<>();
        int n = heights.length;
        int[] result = new int[n];
        int i = n - 1;

        while (i >= 0) {
            while (!mono.empty() && heights[i] > heights[mono.peek()]) {
                result[i] += 1;
                mono.pop();
            }
            if (!mono.empty())
                result[i] += 1;
            mono.add(i);
            i--;
        }
        return result;
    }
}