class Solution {
    public void moveZeroes(int[] nums) {
        int i = 0;
        for (int left = 0; left < nums.length; left++) {
            if (nums[left] != 0) {
                int temp = nums[i];
                nums[i] = nums[left];
                nums[left] = temp;
                i++;
            }
        }

    }
}