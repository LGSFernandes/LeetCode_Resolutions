class Solution:
    def minimumCost(self, nums: list[int], cost: list[int], k: int) -> int:
        n = len(nums)

        prefixNums = [0] * (n + 1)
        prefixCost = [0] * (n + 1)

        for i in range(n):
            prefixNums[i + 1] = prefixNums[i] + nums[i]
            prefixCost[i + 1] = prefixCost[i] + cost[i]

        dp = [0] + [10**30] * n

        for i in range(1, n + 1):
            for j in range(i):
                current = (
                    dp[j]
                    + prefixNums[i] * (prefixCost[i] - prefixCost[j])
                    + k * (prefixCost[n] - prefixCost[j])
                )

                dp[i] = min(dp[i], current)

        return dp[n]


solution = Solution()
print(solution.minimumCost(nums = [3,1,4], cost = [4,6,6], k = 1))
print(solution.minimumCost(nums = [4,8,5,1,14,2,2,12,1], cost = [7,2,8,4,2,2,1,1,2], k = 7))