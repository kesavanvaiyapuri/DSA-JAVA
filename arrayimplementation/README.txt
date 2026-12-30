# Dynamic Array Implementation in Java

## Overview

This project implements a Dynamic Array in Java using a menu-driven program. It supports insertion, deletion, and displaying elements.

## Code Explanation

- **DynamicArray Class:** Manages the array and its operations.
- **Constructor:** Initializes the array with an initial capacity of 16.
- **add():** Inserts an element at the end of the array.
- **expandArray():** Doubles the array capacity when it becomes full using `Arrays.copyOf()`.
- **display():** Displays all stored elements.
- **insertAtpos():** Inserts an element at a specified position by shifting elements to the right.
- **deleteAtpos():** Deletes an element at a specified position by shifting elements to the left.
- **Main Method:** Provides a menu-driven interface using Scanner and switch-case.

## Operations

1. Insert at End
2. Display Array
3. Insert at Specific Position
4. Delete at Specific Position
5. Exit  

**Note:** Array indexing starts from 0.

## Time Complexity

| Operation | Complexity |
| :--- | :--- |
| Insert at End | O(1) Amortized |
| Display | O(n) |
| Insert at Position | O(n) |
| Delete at Position | O(n) |
| Expand Array | O(n) |

## Technologies Used

- Java
- Scanner
- Arrays

## Author

**Kesavan V**

B.Tech – Artificial Intelligence and Data Science

[GitHub Profile](https://github.com/kesavanvaiyapuri)

---

⭐ Part of my Java DSA Practice.
