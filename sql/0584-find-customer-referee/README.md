# 0584 - Find Customer Referee

- **Difficulty:** Easy
- **Language:** MySQL
- **Status:** Accepted (19/19 test cases)

## Approach

I used WHERE with the OR operator to retrieve customers who were referred by someone other than customer 2 or were not referred by anyone.

## Results

- Runtime: 428 ms
- Runtime percentile: Beats 78.66%

## What I Learned

I reinforced my understanding of logical operators and how to handle NULL values using IS NULL.

I also learned the importance of carefully interpreting the problem requirements and identifying the correct column before writing a query.