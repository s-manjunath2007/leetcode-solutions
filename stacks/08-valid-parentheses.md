# Valid Parentheses

- **Difficulty:** Easy
- **Topic:** String, Stack
- **Language:** Java
- **LeetCode:** https://leetcode.com/problems/valid-parentheses/

## Approach

Push opening brackets onto a stack. For each closing bracket, check that the stack is not empty and that its top is the matching opening bracket. The string is valid only if the stack is empty at the end.

## Complexity

- **Time:** O(n)
- **Auxiliary space:** O(n)

## Test Cases

`()[]{}` → `true`; `(]` → `false`.

## Notes

- The Java source file includes a `main()` method for local testing.
- For LeetCode submission, submit the `Solution` class and omit the local `main()` method.
- Add your LeetCode Accepted submission screenshot in this folder as `08-result.png` after your submission is accepted.
