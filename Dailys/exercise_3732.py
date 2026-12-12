class Solution:
    def maximumProduct(self, nums: list[int]) -> int:
        nums.sort()
        n = len(nums)
        limit = 100000

        max_pair_abs = max(
            abs(nums[0] * nums[1]),
            abs(nums[0] * nums[n - 1]),
            abs(nums[n - 2] * nums[n - 1])
        )

        answer = max_pair_abs * limit

        if n >= 4:
            answer = max(
                answer,
                nums[n - 1] * nums[n - 2] * nums[n - 3],
                nums[0] * nums[1] * nums[n - 1]
            )

        return answer


solution = Solution()
print(solution.maximumProduct([-5, 7, 0]))
print(solution.maximumProduct([-4, -2, -1, -3]))
print(solution.maximumProduct([0, 10, 0]))