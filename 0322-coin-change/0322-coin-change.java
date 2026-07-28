import java.util.*;

class Solution {

    public int coinChange(int[] coins, int n) {

        int[] dp = new int[n + 1];

        Arrays.fill(dp, n + 1);

        dp[0] = 0;

        for (int i = 1; i <= n; i++) {

            for (int coin : coins) {

                if (coin <= i) {

                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);

                }
            }
        }

        return dp[n] > n ? -1 : dp[n];
    }
}