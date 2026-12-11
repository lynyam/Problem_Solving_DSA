class Solution {
    public int sumSubarrayMins(int[] arr) {
        int i;
        i = 0;
        int n = arr.length;
        long sum = 0;
        long result = 0;
        Stack<int[]> monotonic = new Stack<>();
        int MOD = 1000000007;


        while (i < n) {
            int count = 1;
            while (!monotonic.empty() && arr[monotonic.peek()[0]] >= arr[i]) {
                int[] pop = monotonic.pop();
                sum = (sum -  ((long)arr[pop[0]] * pop[1])+ MOD) % MOD;
                count += pop[1];
            }
            sum = (sum + (long)count * arr[i]) % MOD;
            monotonic.push(new int[]{i, count});
            result = (result + sum) % MOD;
            i++;
        }
        return (int)(result);
    }
}