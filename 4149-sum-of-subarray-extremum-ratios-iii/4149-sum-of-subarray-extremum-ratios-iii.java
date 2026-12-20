class Solution {
    public long extremumRatioSum(int[] nums) {
         int n = nums.length;
        long ans = 1 , count =1;
        for(int i=1;i<n;i++){
            if(nums[i]==nums[i-1]) count++;
            else count = 1;
            ans += count;
        }
        return ans;
    }
}