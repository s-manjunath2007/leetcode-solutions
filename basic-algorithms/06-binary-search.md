# Binary Search

- **Difficulty:** Easy
- **Topic:** Array, Binary Search
- **Language:** Java
- **LeetCode:** https://leetcode.com/problems/binary-search/

## Approach

On a sorted array, inspect the middle element. If it is smaller than the target, search the right half; otherwise search the left half. Return -1 if absent.

## Complexity

- **Time:** O(log n)
- **Auxiliary space:** O(1)

## Test Cases

`[-1,0,3,5,9,12]`, target `9` → `4`; same array, target `2` → `-1`. The input array must be sorted.

## Notes

- The Java source file includes a `main()` method for local testing.
- For LeetCode submission, submit the `Solution` class and omit the local `main()` method.
- Add your LeetCode Accepted submission screenshot in this folder as `06-result.png` after your submission is accepted.
