from math import isqrt

class Solution:
    def bulbSwitch(self, n: int) -> int:
        return isqrt(n)


solution = Solution()
print(solution.bulbSwitch(3))
print(solution.bulbSwitch(0))
print(solution.bulbSwitch(1))