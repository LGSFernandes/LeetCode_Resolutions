from typing import List

class Solution:
    def arrayChange(self, nums: List[int], operations: List[List[int]]) -> List[int]:
        result = nums[:]

        index_by_value = {
            num: i for i, num in enumerate(result)
        }

        for old_value, new_value in operations:
            index = index_by_value.pop(old_value)

            result[index] = new_value
            index_by_value[new_value] = index

        return result


solution = Solution()
print(solution.arrayChange([1, 2, 4, 6], [[1, 3], [4, 7], [6, 1]]))
print(solution.arrayChange([1, 2], [[1, 3], [2, 1], [3, 2]]))