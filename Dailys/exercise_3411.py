
from typing import List
from math import gcd, lcm

class Solution:
    def maxLength(self, nums: List[int]) -> int:
        max_value = max(nums)
        total_lcm = 1

        for num in nums:
            total_lcm = lcm(total_lcm, num)

        limit = total_lcm * max_value
        answer = 0

        for left in range(len(nums)):
            product = 1
            current_gcd = 0
            current_lcm = 1

            for right in range(left, len(nums)):
                num = nums[right]

                product *= num

                if product > limit:
                    break

                current_gcd = gcd(current_gcd, num)
                current_lcm = lcm(current_lcm, num)

                if product == current_gcd * current_lcm:
                    answer = max(answer, right - left + 1)

        return answer


solution = Solution()
print(solution.maxLength([1, 2, 1, 2, 1, 1, 1]))
print(solution.maxLength([2, 3, 4, 5, 6]))
print(solution.maxLength([1, 2, 3, 1, 4, 5, 1]))