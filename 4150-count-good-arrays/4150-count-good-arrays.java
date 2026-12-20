class Solution {
    public int countGoodArrays(int[] nums) {
         int MOD = 1_000_000_007;
        int[] dp = new int[102];

        for(int i =1;i<=nums[0];i++){
            dp[i] =1;
        }

        for(int i =1;i<nums.length;i++){
            int[] next =new int[102];
            for(int j =  1;j<=nums[i];j++){
                long ways  = (long) dp[j-1] + dp[j] + dp[ j+1];
                next[j] = (int) (ways % MOD);
            }
            dp = next;
        }

        long ans  = 0;
        for(int i =1;i<=nums[nums.length -1];i++){
            ans = (ans+ dp[i]) % MOD;
        }
        return (int) ans;

    }
}