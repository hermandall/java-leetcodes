# Java LeetCode Progression

A structured Java repository for solving LeetCode problems from easy fundamentals toward harder patterns.

The intent is simple:

1. Solve problems in increasing difficulty.
2. Keep each solution small, readable, and tested.
3. Group problems by pattern, not only by LeetCode number.
4. Track reasoning, complexity, and mistakes.

## Requirements

- Java 21+
- Bash
- No Maven or Gradle required

Verified local Java version at project creation: `javac 21.0.11`.

## Quick start

```bash
./scripts/test.sh
```

Run one solution manually:

```bash
./scripts/run.sh easy.arrays.TwoSum
```

## Project layout

```text
src/
  main/java/
    easy/
      arrays/
      math/
      stack/
  test/java/
    TestRunner.java
scripts/
  test.sh
  run.sh
problems.md
```

## Solution format

Each solution should include:

- LeetCode title and number
- Difficulty
- Pattern
- Approach
- Time complexity
- Space complexity

Example:

```java
/**
 * 1. Two Sum
 * Difficulty: Easy
 * Pattern: Hash Map
 * Time: O(n)
 * Space: O(n)
 */
```

## Current starting set

| Order | Problem | Difficulty | Pattern |
|---:|---|---|---|
| 1 | 1. Two Sum | Easy | Hash Map |
| 2 | 9. Palindrome Number | Easy | Math |
| 3 | 20. Valid Parentheses | Easy | Stack |

After these, continue through `problems.md`.
