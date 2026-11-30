class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        int i = 0;
        Stack<Integer> monoStack = new Stack<>();
        Map<Integer, Integer> check2 = new HashMap<>();
        int[] nextGreater = new int[n2];
        Arrays.fill(nextGreater, -1);
        int[] ans = new int[n1];

        while (i < n2) {
            while (monoStack.size() > 0 && nums2[monoStack.peek()] < nums2[i]) {
                nextGreater[monoStack.pop()] = nums2[i];
            }
            monoStack.push(i);
            check2.put(nums2[i], i);
            i++;
        }

        i = 0;
        while (i < n1) {
            ans[i] = nextGreater[check2.get(nums1[i])];
            i++;
        }
        return ans;
    }
}