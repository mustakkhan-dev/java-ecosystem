# Java Programs

A flat collection of 30 standalone, ready-to-run Java programs covering basics, math, data structures, sorting, searching, graphs, dynamic programming, OOP, exception handling, and file I/O.

## Files

### Basics & Math
- `FirstProgram.java` — Hello World, printing, variables
- `SecondProgram.java` — User input (`Scanner`) and arithmetic
- `ThirdProgram.java` — Even/Odd, Positive/Negative, Largest of 3
- `FourthProgram.java` — Calculator using `switch` expression
- `FifthProgram.java` — Multiplication table and prime check
- `SixthProgram.java` — String reverse, palindrome, vowel/consonant count
- `Factorial.java` — Iterative and recursive factorial
- `Fibonacci.java` — Iterative and recursive Fibonacci series

### Arrays, Linked Lists, Stacks & Queues
- `MaxElementArray.java` — Max, min, and second-largest element in an array
- `InsertDeleteArray.java` — Insert and delete elements by index
- `InsertDeleteLinkedList.java` — Singly linked list insert & delete
- `ReverseLinkedList.java` — Iterative and recursive linked list reversal
- `StackUsingLinkedList.java` — Stack using a linked list
- `EnqueueDequeue.java` — Circular queue (`enqueue`, `dequeue`, `peek`)
- `InfixToPostfix.java` — Infix to postfix conversion using a stack
- `ValidParentheses.java` — Balanced brackets checker

### Sorting & Searching
- `BinarySearch.java` — Iterative and recursive binary search
- `BubbleInsertionSelectionSort.java` — Bubble, Insertion, and Selection Sort
- `MergeSort.java` — Divide-and-conquer Merge Sort
- `QuickSortPivotSelection.java` — Quick Sort with FIRST/LAST/MIDDLE/RANDOM pivot
- `RadixSort.java` — Radix Sort with Counting Sort

### Trees, Graphs & Dynamic Programming
- `BinarySearchTree.java` — BST insert, search, delete, inorder traversal
- `GraphBfsDfs.java` — Undirected graph BFS & DFS
- `DijkstraShortestPath.java` — Dijkstra shortest paths with `PriorityQueue`
- `CherryPickup.java` — Cherry Pickup (3D DP memoization)
- `KnapsackDP.java` — 0/1 Knapsack dynamic programming
- `LongestCommonSubsequence.java` — LCS DP with string reconstruction

### Core Java Concepts
- `OopsDemo.java` — Abstraction, encapsulation, inheritance, polymorphism
- `ExceptionHandlingDemo.java` — `try-catch-finally` and custom exceptions
- `FileReadWriteDemo.java` — Reading/writing files using `java.nio.file`

## How to Run Any Program

```bash
# Single-file launch (Java 11+)
java FirstProgram.java

# Or compile and run
javac CherryPickup.java
java CherryPickup
```

## Push to GitHub

```powershell
git init -b main
git add .
git commit -m "Initial commit: 30 standalone Java programs"
git remote add origin https://github.com/<your-username>/<your-repo>.git
git push -u origin main
```
