class Solution {
    public int pivotIndex(int[] nums) {
        //int[] prefix = new int[nums.length];
        //Map<Integer, Integer> prefixMap = new HashMap<>();
        int leftSum = 0;
        int totalSum = 0;

        
        for(int i = 0; i < nums.length; i++) {
           totalSum += nums[i]; 
        }
        

        int i = 0;
        while(i < nums.length){
            if(leftSum == totalSum - leftSum - nums[i]) {
                return i;
            } else {
                leftSum += nums[i]; 
            }
            i++;
        }
        return -1;
    }
}