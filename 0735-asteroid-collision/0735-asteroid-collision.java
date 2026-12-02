class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for (int asteroid : asteroids) {
            while (!stack.empty() && stack.peek() > 0 && asteroid < 0) {
                if (Math.abs(asteroid) > Math.abs(stack.peek())) {
                    stack.pop();
                } else if (Math.abs(asteroid) == Math.abs(stack.peek())) {
                    stack.pop();
                    asteroid = 0;
                    break;
                } else {
                    asteroid = 0;
                    break;
                }
            }
            if (asteroid != 0)
                stack.add(asteroid);
        }
        return stack.stream().mapToInt(Integer::intValue).toArray();
    }
}