"""Split a restaurant bill. All amounts are integer cents."""


def apply_tip(subtotal_cents: int, percent: int) -> int:
    """Return the subtotal plus a percent% tip, rounded half up to the cent."""

    tip_cents = (subtotal_cents * percent + 50) // 100

    return subtotal_cents + tip_cents


def split_evenly(total_cents: int, people: int) -> list[int]:
    """Split the total into one share per person."""

    share, remainder = divmod(total_cents, people)

    return (
        [share + 1] * remainder
        + [share] * (people - remainder)
    )
