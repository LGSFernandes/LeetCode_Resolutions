import unittest

from split import apply_tip, split_evenly


class Cases(unittest.TestCase):
    def test_apply_tip_rounds_half_up(self):
        """A 10% tip on 10.05 is 1.005, which rounds half up to 1.01."""
        self.assertEqual(apply_tip(1005, 10), 1106)

    def test_shares_add_up_to_total(self):
        """Splitting 10.00 three ways must not lose a cent."""
        shares = split_evenly(1000, 3)
        self.assertEqual(
            sum(shares),
            1000,
            f"shares must add up to 1000, got {sum(shares)}",
        )


if __name__ == "__main__":
    unittest.main()
