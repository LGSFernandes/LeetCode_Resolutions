class Solution:
    def digitSum(self, s: str, k: int) -> str:
        while len(s) > k:
            result = ""

            for i in range(0, len(s), k):
                group_sum = sum(int(digit) for digit in s[i:i + k])
                result += str(group_sum)

            s = result

        return s


solution = Solution()
print(solution.digitSum("11111222223", 3))
print(solution.digitSum("00000000", 3))