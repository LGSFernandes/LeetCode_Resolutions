class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        freq = [0] * 26

        for ch in s:
            freq[ord(ch) - ord('a')] += 1

        frequencies = sorted(f for f in freq if f > 0)

        deletions = 0
        remove_count = len(frequencies) - k

        for i in range(remove_count):
            deletions += frequencies[i]

        return deletions


solution = Solution()
print(solution.minDeletion(s = "abc", k = 2))
print(solution.minDeletion(s = "aabb", k = 2))
print(solution.minDeletion(s = "yyyzz", k = 1))