# 0175 - Combine Two Tables

- **Difficulty:** Easy
- **Language:** MySQL

## Approach

I used a LEFT JOIN to combine the Person and Address tables through their common column, personId.

The LEFT JOIN preserves all rows from the Person table, even when a person does not have a corresponding address. In that case, the city and state columns contain NULL values.

## What I Learned

- How to use INNER JOIN, LEFT JOIN and RIGHT JOIN.
- How to identify the left and right tables.
- How to define a matching condition using ON.
- How SQL handles unmatched rows using NULL.
- How to use table aliases.