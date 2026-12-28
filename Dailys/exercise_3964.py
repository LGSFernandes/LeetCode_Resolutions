class Solution:
    def minLights(self, lights: list[int]) -> int:
        n = len(lights)
        diff = [0] * (n + 1)

        for i, v in enumerate(lights):
            if v > 0:
                left = max(0, i - v)
                right = min(n - 1, i + v)

                diff[left] += 1
                diff[right + 1] -= 1

        active = 0
        count = 0
        answer = 0

        for i in range(n):
            active += diff[i]

            if active > 0:
                answer += (count + 2) // 3
                count = 0
            else:
                count += 1

        answer += (count + 2) // 3

        return answer


solution = Solution()
print(solution.minLights(lights = [0,0,0,0]))
print(solution.minLights(lights = [0,0,2,0]))