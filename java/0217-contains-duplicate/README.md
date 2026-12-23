# 0217 - Contains Duplicate

- **Difficulty:** Easy
- **Language:** Java

## Approach

I used nested loops to compare each element with the remaining elements in the array.

The inner loop starts at `i + 1` to avoid comparing an element with itself or checking the same pair twice.

If two equal elements are found, the method immediately returns `true`. Otherwise, it returns `false`.

## Complexity

- Time complexity: O(n²) in the worst case.
- Space complexity: O(1).

## What I Learned

I reinforced my understanding of nested loops and how to use an early return to avoid unnecessary comparisons.

I was also introduced to Big O notation and learned why nested loops can become inefficient when the input size increases.