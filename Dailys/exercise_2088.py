class Solution:
    def countPyramids(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        dp = [row[:] for row in grid]
        answer = 0

        for r in range(m - 2, -1, -1):
            for c in range(1, n - 1):
                if grid[r][c] == 1:
                    dp[r][c] = 1 + min(
                        dp[r + 1][c - 1],
                        dp[r + 1][c],
                        dp[r + 1][c + 1]
                    )
                    answer += dp[r][c] - 1

        dp = [row[:] for row in grid]

        for r in range(1, m):
            for c in range(1, n - 1):
                if grid[r][c] == 1:
                    dp[r][c] = 1 + min(
                        dp[r - 1][c - 1],
                        dp[r - 1][c],
                        dp[r - 1][c + 1]
                    )
                    answer += dp[r][c] - 1

        return answer


solution = Solution()
print(solution.countPyramids([[0, 1, 1, 0], [1, 1, 1, 1]]))
print(solution.countPyramids([[1, 1, 1], [1, 1, 1]]))
print(solution.countPyramids([[1, 1, 1, 1, 0], [1, 1, 1, 1, 1], [1, 1, 1, 1, 1], [0, 1, 0, 0, 1]]))