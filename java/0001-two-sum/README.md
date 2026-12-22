# 0001 - Two Sum

- **Difficulty:** Easy
- **Language:** Java

## Approach

I used nested loops to compare pairs of elements in the array.
The outer loop advances after the inner loop finishes.

The inner loop starts at i + 1 to avoid comparing an element
with itself or checking the same pair twice.

When the sum of two elements equals the target, their
indices are stored in an array.

## Complexity

- Time complexity: O(n²)
- Space complexity: O(1)

## What I Learned

I learned that when an integer array is initialized with
a fixed size in Java, all its elements are initialized to zero.

I also reinforced my understanding of how nested loops work
and how to return an array from a method.