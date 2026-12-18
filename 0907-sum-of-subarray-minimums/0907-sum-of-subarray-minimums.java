class Solution {
    public int sumSubarrayMins(int[] arr) {
        Stack<int[]> mono = new Stack<>();
        int MOD = 1000_000_007;
        long result = 0;
        int i = 0;
        int n = arr.length;
        long sum = 0;
        //(a + b)%M = (a%M + b%M)%M
        //(a - b)%M = (a%M - b%M + M)%M

        while (i < n) {
            int count = 1;
            while (!mono.empty() && arr[mono.peek()[0]] > arr[i]) {
                int[] pop = mono.pop();
                count += pop[1];
                sum = (sum - (long)arr[pop[0]] * pop[1] + MOD) % MOD;
            }
            mono.push(new int[]{i, count});
            sum = (sum + (long)arr[i] * count) % MOD;
            result = (result + sum) % MOD;
            i++;
        }
        return (int)result;
        
    }
}