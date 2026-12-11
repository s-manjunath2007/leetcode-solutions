# Longest Common Prefix

- **Difficulty:** Easy
- **Topic:** String
- **Language:** Java
- **LeetCode:** https://leetcode.com/problems/longest-common-prefix/

## Approach

Start with the first string as the prefix. For each other string, remove the last character until that string starts with the prefix. Return an empty string if no prefix remains.

## Complexity

- **Time:** O(S)
- **Auxiliary space:** O(1) auxiliary

## Test Cases

`[flower, flow, flight]` → `fl`; `[dog, racecar, car]` → `""`. Here S is the total number of characters examined.

## Notes

- The Java source file includes a `main()` method for local testing.
- For LeetCode submission, submit the `Solution` class and omit the local `main()` method.
- Add your LeetCode Accepted submission screenshot in this folder as `05-result.png` after your submission is accepted.
