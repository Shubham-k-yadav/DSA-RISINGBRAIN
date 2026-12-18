class Solution {
    public int largestRectangleArea(int[] h) {
        Stack<Integer> stack = new Stack<>();

        int ans = 0;

        for (int i = 0; i < h.length; i++) {

            while (!stack.isEmpty() && h[stack.peek()] > h[i]) {
                int popElement = stack.pop();

                if (stack.isEmpty()) {
                    int width = i - (-1) - 1;
                    ans = Math.max(h[popElement] * width, ans);
                } else {
                    int width = i - stack.peek() - 1;
                    ans = Math.max(h[popElement] * width, ans);
                }
            }

            stack.push(i);
        }

        while (!stack.isEmpty()) {
            int popElement = stack.pop();

            int left = stack.isEmpty() ? -1 : stack.peek();

            int width = h.length - left - 1;

            ans = Math.max(ans, h[popElement] * width);
        }
        return ans;
    }
}