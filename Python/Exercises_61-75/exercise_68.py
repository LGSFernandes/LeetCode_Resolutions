from typing import List

class Solution:
    def fullJustify(self, words: List[str], maxWidth: int) -> List[str]:
        result = []
        n = len(words)
        i = 0

        while i < n:
            j = i
            total_letters = 0

            while (
                j < n
                and total_letters + len(words[j]) + (j - i) <= maxWidth
            ):
                total_letters += len(words[j])
                j += 1

            word_count = j - i
            spaces = maxWidth - total_letters

            if j == n or word_count == 1:
                line = " ".join(words[i:j])
                line = line.ljust(maxWidth)

            else:
                gaps = word_count - 1
                base_spaces = spaces // gaps
                extra_spaces = spaces % gaps

                parts = []

                for k in range(gaps):
                    parts.append(words[i + k])

                    gap_size = base_spaces + (1 if k < extra_spaces else 0)
                    parts.append(" " * gap_size)

                parts.append(words[j - 1])
                line = "".join(parts)

            result.append(line)
            i = j

        return result


solution = Solution()
print(solution.fullJustify(words = ["This", "is", "an", "example", "of", "text", "justification."], maxWidth = 16))
print(solution.fullJustify(words = ["What", "must", "be", "acknowledgment", "shall", "be"], maxWidth = 16))
print(solution.fullJustify(words = ["Science", "is", "what", "we", "understand", "well", "enough", "to", "explain", "to", "a", "computer.", "Art", "is", "everything", "else", "we", "do"], maxWidth = 20))
