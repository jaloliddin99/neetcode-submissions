class Solution {
    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;

        for(int coin: coins){
            for(int i = coin; i <= amount; i++){
                dp[i] += dp[i - coin]; // dp[1 - 1] = dp[0] -> dp[1] = 1
                                       // dp[2] += dp[2-1] -> dp[1]
            }
        }

        return dp[amount];
    }
}




