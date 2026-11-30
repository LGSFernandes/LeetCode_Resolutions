from typing import List


class Cashier:

    def __init__(self, n: int, discount: int, products: List[int], prices: List[int]):
        self.n = n
        self.discount = discount
        self.customer_count = 0
        self.prices = [0] * 201

        for product, price in zip(products, prices):
            self.prices[product] = price

    def getBill(self, product: List[int], amount: List[int]) -> float:
        self.customer_count += 1

        bill = 0

        for i in range(len(product)):
            bill += self.prices[product[i]] * amount[i]

        if self.customer_count % self.n == 0:
            bill *= (100 - self.discount) / 100.0

        return float(bill)


solution = Cashier()
print(solution.getBill(["Cashier","getBill","getBill","getBill","getBill","getBill","getBill","getBill"]
[[3,50,[1,2,3,4,5,6,7],[100,200,300,400,300,200,100]],[[1,2],[1,2]],[[3,7],[10,10]],[[1,2,3,4,5,6,7],[1,1,1,1,1,1,1]],[[4],[10]],[[7,3],[10,10]],[[7,5,3,1,6,4,2],[10,10,10,9,9,9,7]],[[2,3,5],[5,3,2]]]))