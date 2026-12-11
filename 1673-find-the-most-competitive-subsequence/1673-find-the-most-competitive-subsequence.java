class Solution {
    public int[] mostCompetitive(int[] nums, int k) {
        //Imagine k = 3 the most competitive Subsequence will
        // be [a, b, c] and a will be the lower as possible at 
        // this index same for b and c
        //the problem in that case could become to search the 
        //lower number at each index to create the most competitive
        //sub. The oder is importante
        //now let imagie nums [3 2 1] and k=3 
        //so ower [a b c] most competitive if i follow my explanation
        //a could be 1 because 1 is the lower between 3 2 1.
        //but if i choose 1 i cannot have an sub 
        // it means if i start to choose a = 3 if i see when i m
        // walking through the array that lower number exist, before replace
        //i have to make sure that the rest of array contains suffisant number
        // to ensure the order to have the lower i will use monotonic incresing stack
        // but with contrainte to check if it safe to replace or remove
        // to do that, i will use variable remove intialise to nums.lenght - k

        Stack<Integer> monotonic = new Stack<>();
        int n = nums.length;
        int i = 0;
        int remove = n - k;

        while (i < n) {
            while (!monotonic.empty() && nums[monotonic.peek()] > nums[i] && remove > 0) {
                remove--;
                monotonic.pop();
            }
            monotonic.push(i);
            i++;
        }
        System.out.println(monotonic);
        int[] result = new int[k];
        i = k - 1;
        while (!monotonic.empty()) {
            int index = monotonic.pop();
            if (monotonic.size() < k) {
                result[i] = nums[index];
                i--;
            }
        }
        return result;
    }
}