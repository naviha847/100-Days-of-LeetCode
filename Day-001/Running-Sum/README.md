# Day 01 – Running Sum of 1D Array

**LeetCode Problem:** 1480  
**Difficulty:** Easy  
**Language:** Java

## Problem Description
Given an array, return an array where each element is the sum of all the elements from index 0 to the current index.

## Approaches

### 1. Brute Force
- Used nested loops.
- Calculated the sum independently for each index.
- Time Complexity: O(n²)
- Auxiliary Space: O(n)

### 2. Optimized Approach
- Used a single loop.
- Reused the previously calculated running sum.
- Modified the original array.
- Time Complexity: O(n)
- Auxiliary Space: O(1)

## Key Learning
Learned how to solve the same problem using brute-force and optimized approaches and compare their time and space complexities.

**Status:** Completed
