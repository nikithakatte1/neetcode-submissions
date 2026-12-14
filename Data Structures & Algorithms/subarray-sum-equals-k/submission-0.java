class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        int target = 0;
        int currentSum = 0;
        Map<Integer, Integer> prefixSum = new HashMap<>();
        prefixSum.put(0,1);
        for(int i = 0; i < nums.length; i++) {
            currentSum += nums[i];
            target = currentSum - k;

            if(prefixSum.containsKey(target)) {
                count += prefixSum.get(target);
            }
            prefixSum.put(currentSum, prefixSum.getOrDefault(currentSum,0)+1);
        }
        return count;
    }
}