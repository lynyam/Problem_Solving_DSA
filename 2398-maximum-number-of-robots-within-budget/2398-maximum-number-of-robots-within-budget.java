class Solution {
    public int maximumRobots(int[] chargeTimes, int[] runningCosts, long budget) {
        int left = 0;
        int right = 0;
        long runCostSum = 0;
        int n = runningCosts.length;
        Deque<Integer> mono = new LinkedList<>();
        int result = 0;

        while (right < n) {
            while (!mono.isEmpty() && chargeTimes[mono.peekLast()] < chargeTimes[right]) {
                mono.pollLast();
            }
            mono.addLast(right);

            runCostSum += runningCosts[right];
            while (!mono.isEmpty() && (chargeTimes[mono.peekFirst()] + (right - left + 1) * runCostSum) > budget) {
                runCostSum -= runningCosts[left];
                if (left == mono.peekFirst()) {
                    mono.pollFirst();
                }
                left++;
            }
            result = Math.max(result, right - left + 1);
            right++;
        }
        return result;
    }
}