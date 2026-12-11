# Move Zeroes

- **Difficulty:** Easy
- **Topic:** Array, Two Pointers
- **Language:** Java
- **LeetCode:** https://leetcode.com/problems/move-zeroes/

## Approach

Copy each non-zero value forward in its original order. Then fill the remaining positions with zeroes. This modifies the input array in place.

## Complexity

- **Time:** O(n)
- **Auxiliary space:** O(1)

## Test Cases

`[0,1,0,3,12]` → `[1,3,12,0,0]`; `[0,0,0]` → `[0,0,0]`.

## Notes

- The Java source file includes a `main()` method for local testing.
- For LeetCode submission, submit the `Solution` class and omit the local `main()` method.
- Add your LeetCode Accepted submission screenshot in this folder as `07-result.png` after your submission is accepted.
