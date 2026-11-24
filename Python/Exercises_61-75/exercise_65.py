
class Solution:
    def isNumber(self, s: str) -> bool:
        num_seen = False
        dot_seen = False
        exp_seen = False

        for i, char in enumerate(s):
            if char.isdigit():
                num_seen = True

            elif char == '.':
                if dot_seen or exp_seen:
                    return False

                dot_seen = True

            elif char in ('e', 'E'):
                if exp_seen or not num_seen:
                    return False

                exp_seen = True
                num_seen = False

            elif char in ('+', '-'):
                if i > 0 and s[i - 1] not in ('e', 'E'):
                    return False

            else:
                return False

        return num_seen


solution = Solution()
print(solution.isNumber("0"))
print(solution.isNumber("e"))
print(solution.isNumber("."))