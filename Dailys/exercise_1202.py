from typing import List
from collections import defaultdict

class Solution:
    def smallestStringWithSwaps(
        self,
        s: str,
        pairs: List[List[int]]
    ) -> str:
        n = len(s)

        parent = list(range(n))
        size = [1] * n

        def find(x: int) -> int:
            if parent[x] != x:
                parent[x] = find(parent[x])

            return parent[x]

        def union(a: int, b: int) -> None:
            root_a = find(a)
            root_b = find(b)

            if root_a == root_b:
                return

            if size[root_a] < size[root_b]:
                root_a, root_b = root_b, root_a

            parent[root_b] = root_a
            size[root_a] += size[root_b]

        for a, b in pairs:
            union(a, b)

        groups = defaultdict(list)

        for i in range(n):
            root = find(i)
            groups[root].append(s[i])

        for chars in groups.values():
            chars.sort(reverse=True)

        answer = []

        for i in range(n):
            root = find(i)
            answer.append(groups[root].pop())

        return ''.join(answer)


solution = Solution()
print(solution.smallestStringWithSwaps(s = "dcab", pairs = [[0,3],[1,2]]))
print(solution.smallestStringWithSwaps(s = "dcab", pairs = [[0,3],[1,2],[0,2]]))
print(solution.smallestStringWithSwaps(s = "cba", pairs = [[0,1],[1,2]]))