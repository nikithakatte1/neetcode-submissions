class Solution {
    public int maxArea(int[] heights) {
        int res = 0;
        int i = 0;
        int j = heights.length - 1;
        while(i < j){
            int minValue = Math.min(heights[i], heights[j]);
            res = Math.max(res, minValue * (j - i));
            if(heights[i] < heights[j]) {
                i++;
            } else {
                j--;
            }
        }
        return res;
    }
}
