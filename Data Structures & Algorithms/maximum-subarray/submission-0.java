class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int sum = 0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            if(sum<0){
                sum = 0;
            }
            sum+=nums[i];
            maxSum = Math.max(sum,maxSum);
            
        }
        return maxSum;
    }
}
