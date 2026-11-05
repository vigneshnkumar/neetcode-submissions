# Daily Coding Practice — Python

A log of my daily coding practice, organized by topic. Each solution is commented and explained: the approach, the reasoning, and the time and space complexity are noted in the code.

Problems come from [NeetCode.io](https://neetcode.io) (synced automatically) and other platforms (added by hand).

Topics:

- **Data Structures:** problems grouped by the structure that solves them (hash maps and sets, stacks, ...)
- **Patterns:** reusable problem-solving techniques (two pointers, ...)
- **Python Basics:** language fundamentals

---

## Featured solutions

Where a problem has several attempts, the **latest attempt** is listed here. Earlier attempts are kept in the folder so the progression is visible.

| # | Problem | Topic | Approach | Time | Space | Solution |
|---|---|---|---|---|---|---|
| # | Problem | Topic | Approach | Time | Space | Solution |
|---|---|---|---|---|---|---|
| 1 | Contains Duplicate | Data Structures / Hash Maps & Sets | Hash set, stop on first repeat | O(n) | O(n) | [submission-0.py](<Data Structures/Hash Maps %26 Sets/duplicate-integer/submission-0.py>) |
| 2 | Valid Anagram | Data Structures / Hash Maps & Sets | Compare character frequency counters | O(n) | O(1)* | [submission-2.py](<Data Structures/Hash Maps %26 Sets/is-anagram/submission-2.py>) |
| 3 | Two Sum | Data Structures / Hash Maps & Sets | Hash map of seen values, look up the complement | O(n) | O(n) | [submission-0.py](<Data Structures/Hash Maps %26 Sets/two-integer-sum/submission-0.py>) |
| 4 | Valid Parentheses | Data Structures / Stacks | Push openers, pop and match on closers | O(n) | O(n) | [submission-3.py](<Data Structures/Stacks/validate-parentheses/submission-3.py>) |
| 5 | Valid Palindrome | Patterns / Two Pointers | Strip non-alphanumerics, compare with reverse | O(n) | O(n) | [submission-0.py](<Patterns/Two Pointers/is-palindrome/submission-0.py>) |
| 6 | Reverse String | Patterns / Two Pointers | Swap inward from both ends, in place | O(n) | O(1) | [submission-0.py](<Patterns/Two Pointers/reverse-string/submission-0.py>) |

\* The alphabet is fixed (26 letters), so the counter's size does not grow with input.

### Python Basics

| Topic | Notes | Solution |
|---|---|---|
| Type casting | Converting between `float` and `int` with `int()` | [submission-0.py](<Python Basics/python-type-casting/submission-0.py>) |

---

## Key ideas

- **Hash tables for lookup.** Two Sum and Contains Duplicate trade O(n) extra memory for O(1) membership checks, turning an O(n²) nested loop into a single pass.
- **Two pointers.** Reverse String and Valid Palindrome shrink a range from both ends, avoiding extra storage.
- **Stacks for matching.** Valid Parentheses uses last-in, first-out order to match each closing bracket with the most recent opener.

---

## Repository layout

```
<category>/
  <subtopic>/
    <problem-slug>/
      submission-0.py   ← first attempt
      submission-1.py   ← later attempts, in order
```

Categories:

- `Data Structures/` — grouped by structure (`Hash Maps & Sets/`, `Stacks/`, ...)
- `Patterns/` — grouped by technique (`Two Pointers/`, ...)
- `Python Basics/` — language fundamentals

---

## Running the solutions

Each file defines a `Solution` class in the form used by NeetCode, so the methods can be called directly:

```python
s = Solution()
print(s.twoSum([2, 7, 11, 15], 9))   # [0, 1]
```

No dependencies beyond the Python standard library.

---

## About this repository

Solutions are pushed here by NeetCode's GitHub Sync feature, so new attempts appear automatically. Sync is configured at [neetcode.io/profile/github](https://neetcode.io/profile/github).
