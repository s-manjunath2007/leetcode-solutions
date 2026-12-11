# Best Time to Buy and Sell Stock

- **Difficulty:** Easy
- **Topic:** Array, Greedy
- **Language:** Java
- **LeetCode:** https://leetcode.com/problems/best-time-to-buy-and-sell-stock/

## Approach

Track the minimum price seen so far. At each day, calculate the profit from selling at today's price and update the maximum profit.

## Complexity

- **Time:** O(n)
- **Auxiliary space:** O(1)

## Test Cases

`[7,1,5,3,6,4]` → `5`; `[7,6,4,3,1]` → `0`.

## Notes

- The Java source file includes a `main()` method for local testing.
- For LeetCode submission, submit the `Solution` class and omit the local `main()` method.
- Add your LeetCode Accepted submission screenshot in this folder as `04-result.png` after your submission is accepted.
