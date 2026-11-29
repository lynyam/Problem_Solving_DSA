class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> montonicDecr = new Stack<>();
        int n = temperatures.length;
        int[] answer = new int[n];
        int i = 0;
        
        while (i < n) {
            while (montonicDecr.size() > 0 && temperatures[montonicDecr.peek()] < temperatures[i]) {
                int pastIndex = montonicDecr.pop();
                answer[pastIndex] = i - pastIndex;
            }
            montonicDecr.push(i);
            i++;
        }
        return answer;
    }
    //let me explain here because my ipad had battery low
    //- each warmer temp potentially help resolve lowe temp problem, after resolving we don't need to keep the lower
    //- also if temp is lower than prev we have to keep it until resolve our question (the next warmer)
    //so with this in mind we know that we will keep only temperature that variate in decreasing orther. and to ensure this order we will remove all higer temperature in LIFO style
    //so by using stack for LIFO and monotonic algo we could have en DS that keep our decreasing order.
    //How to found the number of day?
    //We have to keep the index of each temp in our stack because it represent the day index. 
    //when we will start to invalidate a temp because we have warmer,  we could simply make difference between the index of warmer and index that we want to remove.
}
//