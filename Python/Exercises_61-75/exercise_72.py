class Solution:
    def minDistance(self, word1: str, word2: str) -> int:
        if len(word2) > len(word1):
            word1, word2 = word2, word1

        m = len(word1)
        n = len(word2)

        dp = list(range(n + 1))

        for i in range(1, m + 1):
            prev_diagonal = dp[0]
            dp[0] = i

            for j in range(1, n + 1):
                previous = dp[j]

                if word1[i - 1] == word2[j - 1]:
                    dp[j] = prev_diagonal
                else:
                    dp[j] = 1 + min(
                        dp[j],
                        dp[j - 1],
                        prev_diagonal
                    )

                prev_diagonal = previous

        return dp[n]


solution = Solution()
print(solution.minDistance("horse", "ros"))
print(solution.minDistance("intention", "execution"))