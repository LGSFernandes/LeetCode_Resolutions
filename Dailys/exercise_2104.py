from typing import List

class Solution:
    def subArrayRanges(self, nums: List[int]) -> int:
        n = len(nums)

        pg = [-1] * n
        ng = [n] * n
        ps = [-1] * n
        ns = [n] * n

        stack = []

        for i in range(n):
            while stack and nums[stack[-1]] <= nums[i]:
                stack.pop()
            pg[i] = stack[-1] if stack else -1
            stack.append(i)

        stack.clear()

        for i in range(n - 1, -1, -1):
            while stack and nums[stack[-1]] < nums[i]:
                stack.pop()
            ng[i] = stack[-1] if stack else n
            stack.append(i)

        stack.clear()

        for i in range(n):
            while stack and nums[stack[-1]] >= nums[i]:
                stack.pop()
            ps[i] = stack[-1] if stack else -1
            stack.append(i)

        stack.clear()

        for i in range(n - 1, -1, -1):
            while stack and nums[stack[-1]] > nums[i]:
                stack.pop()
            ns[i] = stack[-1] if stack else n
            stack.append(i)

        ans = 0

        for i in range(n):
            max_count = (i - pg[i]) * (ng[i] - i)
            min_count = (i - ps[i]) * (ns[i] - i)

            ans += nums[i] * (max_count - min_count)

        return ans


solution = Solution()
print(solution.subArrayRanges(nums = [1,2,3]))
print(solution.subArrayRanges(nums = [1,3,3]))
print(solution.subArrayRanges(nums = [4,-2,-3,4,1]))