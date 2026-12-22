class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> stack = new ArrayDeque<>();
        int n = temperatures.length - 1;
        int[] res = new int[temperatures.length];

        for(int i = n; i >= 0 ; i--) {
            while((!stack.isEmpty()) && (temperatures[stack.peek()] <= temperatures[i])) {
                stack.pop();
            }
            if(stack.isEmpty()) {
                res[i] = 0;
            } else {
                res[i] = stack.peek() - i;
            }
            stack.push(i);
            
        }
        return res;
    }
}
