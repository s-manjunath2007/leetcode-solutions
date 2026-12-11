# Valid Anagram

- **Difficulty:** Easy
- **Topic:** String, Counting
- **Language:** Java
- **LeetCode:** https://leetcode.com/problems/valid-anagram/

## Approach

If lengths differ, return false. Count each lowercase English letter in the first string and subtract counts for the second. All counts must be zero.

## Complexity

- **Time:** O(n)
- **Auxiliary space:** O(1)

## Test Cases

`anagram`, `nagaram` → `true`; `rat`, `car` → `false`. Assumes lowercase English letters, matching the standard problem constraints.

## Notes

- The Java source file includes a `main()` method for local testing.
- For LeetCode submission, submit the `Solution` class and omit the local `main()` method.
- Add your LeetCode Accepted submission screenshot in this folder as `03-result.png` after your submission is accepted.
