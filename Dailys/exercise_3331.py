
from typing import List

class Solution:
    def findSubtreeSizes(self, parent: List[int], s: str) -> List[int]:
        n = len(parent)

        children = [[] for _ in range(n)]

        for i in range(1, n):
            children[parent[i]].append(i)

        answer = [1] * n
        previous = [-1] * n
        last = [-1] * 26

        stack = [0]

        while stack:
            event = stack.pop()

            if event >= 0:
                u = event
                c = ord(s[u]) - ord('a')

                previous[u] = last[c]
                last[c] = u

                stack.append(~u)

                for v in children[u]:
                    stack.append(v)

            else:
                u = ~event
                c = ord(s[u]) - ord('a')

                last[c] = previous[u]

                p = previous[u] if previous[u] != -1 else parent[u]

                if p != -1:
                    answer[p] += answer[u]

        return answer


solution = Solution()
print(solution.findSubtreeSizes([-1, 0, 0, 1, 1, 1], "abaabc"))
print(solution.findSubtreeSizes([-1, 0, 4, 0, 1], "abbba"))