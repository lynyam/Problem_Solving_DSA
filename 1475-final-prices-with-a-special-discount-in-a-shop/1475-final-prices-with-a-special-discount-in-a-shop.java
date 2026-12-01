class Solution {
    public int[] finalPrices(int[] prices) {
        Stack<Integer> monoNonDec = new Stack<>();
        int i = 0;
        int n = prices.length;
        //int[] answer = new int[n];

        while (i < n) {
            //answer[i] = prices[i];
            while (!monoNonDec.isEmpty() && prices[i] <= prices[monoNonDec.peek()]) {
                prices[monoNonDec.pop()] -= prices[i];
            }
            monoNonDec.push(i);
            i++;
        }
        return prices;
    }
}