# Coding Practice

A log of coding problems and language exercises in Java and Python.

- [Java exercises](java/) are grouped into small classes. Start with `BasicsDemo` for casts, parsing, and overloads, `TestPractice` for methods and test results, or `EvenSum` and `NumberChecker` for numeric examples. `ArrayPractice` and `StringPractice` contain methods to call from a scratch program or the IDE.
- [Python problems](python/problems/) each have a folder named after the NeetCode problem slug. Numbered submissions preserve earlier attempts.
- [Python basics](python/basics/) contains language exercises such as [type casting](python/basics/python-type-casting/submission-0.py).

## Python problem index

| Problem | Approach | Time | Extra space | Latest attempt |
|---|---|---|---|---|
| Contains Duplicate | Stop when a value repeats in a set | O(n) | O(n) | [Solution](python/problems/duplicate-integer/submission-0.py) |
| Valid Anagram | Compare character frequencies | O(n) | O(1) for a fixed alphabet | [Solution](python/problems/is-anagram/submission-2.py) |
| Two Sum | Look up each value's complement in a map | O(n) | O(n) | [Solution](python/problems/two-integer-sum/submission-0.py) |
| Valid Parentheses | Match each closer with the latest opener on a stack | O(n) | O(n) | [Solution](python/problems/validate-parentheses/submission-3.py) |
| Valid Palindrome | Filter and lowercase the text, then compare it with its reverse | O(n) | O(n) | [Solution](python/problems/is-palindrome/submission-0.py) |
| Reverse String | Swap characters from both ends in place | O(n) | O(1) | [Solution](python/problems/reverse-string/submission-0.py) |

## Run the exercises

Compile the Java classes and run a demo from the repository root with a JDK:

```powershell
javac -d out java/*.java
java -cp out BasicsDemo
```

For Python, paste a submission into the NeetCode editor, or load it locally and call its `Solution` method with sample inputs. Earlier submissions remain available for comparison.

This repository also receives submissions through [NeetCode GitHub Sync](https://neetcode.io/profile/github). If a synced attempt lands elsewhere in the repository, move it into the corresponding problem folder when organizing new practice.
