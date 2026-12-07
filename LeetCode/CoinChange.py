import math

class Solution:
    def coinChange(self, coins: list[int], amount: int) -> int:
        dp= [math.inf] * (amount + 1)
        dp[0]= 0
        for coin in coins:
            for currentAmount in range(amount+1):
                if (currentAmount-coin >= 0):
                    dp[currentAmount]= min(dp[currentAmount-coin], dp[currentAmount])
        return dp[-1] if dp[-1]!=math.inf else -1

    #     0    1      2     3     4     5      6
    # 1   0    1      2     3     4     5      3
    # 3   0    1      2     1     2     3      2
    # 4   0    1      2     1     1     2      2

