class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        // I hve to store the max during my traversal
        // every time i have new max i could clean all max lower to it.
        //also when I reach k each time i add new number i must clean elder max. who will be left most in my store.
        // to keep the remove b front 0(n) i will use linkedList,
        //also i have to add and remove by tail, deque is a good data structure for that. we could implement it with double linkedList.

        Deque<Integer> deque = new LinkedList<>();
        int sum = 0;
        int n = nums.length;
        int[] answer = new int[n - k + 1];
        int i = 0;
        int j = 0;

        while (i < n) {
            while (deque.size() > 0 && nums[deque.peekLast()] < nums[i]) {
                deque.removeLast();
            }
            deque.offer(i);
            if (i >= k - 1) {
                answer[j] = nums[deque.getFirst()];
                j++;
                if (deque.getFirst() == i - k + 1)
                    deque.removeFirst();
            }
            i++;
        }
        return answer;
    }
}