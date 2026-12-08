from typing import List

class Solution:
    def minimumAverageDifference(self, nums: List[int]) -> int:
        total_sum = sum(nums)
        prefix_sum = 0

        min_difference = float('inf')
        answer = 0
        n = len(nums)

        for i in range(n):
            prefix_sum += nums[i]

            left_avg = prefix_sum // (i + 1)

            right_count = n - i - 1
            right_avg = (
                (total_sum - prefix_sum) // right_count
                if right_count > 0 else 0
            )

            difference = abs(left_avg - right_avg)

            if difference < min_difference:
                min_difference = difference
                answer = i

        return answer


solution = Solution()
print(solution.minimumAverageDifference([2, 5, 3, 9, 5, 3]))
print(solution.minimumAverageDifference([0]))