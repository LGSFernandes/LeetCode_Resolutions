class Solution:
    def climbStairs(self, n: int) -> int:
        if n <= 2:
            return n

        previous = 1
        current = 2

        for _ in range(3, n + 1):
            next_ways = previous + current
            previous = current
            current = next_ways

        return current


solution = Solution()
print(solution.climbStairs(2))
print(solution.climbStairs(3))