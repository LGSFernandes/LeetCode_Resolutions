from typing import List
from collections import defaultdict

from Dailys.exercise_462 import solution

class Solution:
    def validArrangement(self, pairs: List[List[int]]) -> List[List[int]]:
        graph = defaultdict(list)
        degree = defaultdict(int)

        for start, end in pairs:
            graph[start].append(end)
            degree[start] += 1
            degree[end] -= 1

        start_node = pairs[0][0]

        for node, balance in degree.items():
            if balance == 1:
                start_node = node
                break

        stack = [start_node]
        path = []

        while stack:
            node = stack[-1]

            if graph[node]:
                stack.append(graph[node].pop())
            else:
                path.append(stack.pop())

        path.reverse()

        return [
            [path[i], path[i + 1]]
            for i in range(len(path) - 1)
        ]


solution = Solution()
print(solution.validArrangement([[5, 1], [4, 5], [11, 9], [9, 4]]))
print(solution.validArrangement([[1, 3], [3, 2], [2, 1]]))
print(solution.validArrangement([[1, 2], [1, 3], [2, 1]]))