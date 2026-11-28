from typing import List

class Solution:
    def maximumSaleItems(self, items: List[List[int]], budget: int) -> int:
        n = len(items)
        max_factor = max(factor for factor, _ in items)
        min_price = min(price for _, price in items)

        freq = [0] * (max_factor + 1)

        for factor, _ in items:
            freq[factor] += 1

        gain = [0] * (max_factor + 1)

        for factor in range(1, max_factor + 1):
            if freq[factor] == 0:
                continue

            count = 0

            for multiple in range(factor, max_factor + 1, factor):
                count += freq[multiple]

            gain[factor] = count - 1

        items.sort(key=lambda item: item[1])

        answer = 0

        for factor, price in items:
            if price > 2 * min_price:
                break

            take = min(gain[factor], budget // price)

            answer += 2 * take
            budget -= take * price

        answer += budget // min_price

        return answer


solution = Solution()
print(solution.maximumSaleItems([[1, 6], [2, 4], [3, 5]], 19))
print(solution.maximumSaleItems([[2, 8], [1, 10], [6, 6], [4, 12], [5, 20], [5, 17]], 35))