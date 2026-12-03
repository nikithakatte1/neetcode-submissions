class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int res = 0;
        int l = 0;
        int[] sumArr = new int[arr.length +1];
        
        for(int i = 0; i < arr.length; i++) {
            sumArr[i+1] = sumArr[i] + arr[i];
        }
        for(int r = k-1 ; r < arr.length; r++) {
            int sum = sumArr[r+1] - sumArr[l];
                if(sum/k >= threshold){
                res++;
            }
            l++;
        }
        return res;

    }
}