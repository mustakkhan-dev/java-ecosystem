# Java & Related Languages

![Java](https://img.shields.io/badge/Java-JDK%2017%2B-ED8B00?logo=openjdk&logoColor=white)
![Ecosystem](https://img.shields.io/badge/Scope-Java%20%26%20JVM%20Ecosystem-4A5568)
![Programs](https://img.shields.io/badge/Java%20Programs-30-2B6CB0)
![Status](https://img.shields.io/badge/Status-Active-2F855A)

A curated repository of **Java** and **Java-related language** programs, examples, and core computer science implementations. Designed for learning, quick reference, and interview preparation, the codebase focuses on clean, standalone, ready-to-run source files covering fundamentals through advanced algorithms and core language features.

---

## Table of Contents

- [Overview](#overview)
- [Repository Highlights](#repository-highlights)
- [Program Catalog](#program-catalog)
  - [Basics & Math](#basics--math)
  - [Arrays, Linked Lists, Stacks & Queues](#arrays-linked-lists-stacks--queues)
  - [Sorting & Searching](#sorting--searching)
  - [Trees, Graphs & Dynamic Programming](#trees-graphs--dynamic-programming)
  - [Core Java Concepts](#core-java-concepts)
- [Related Languages & Ecosystem](#related-languages--ecosystem)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Project Structure](#project-structure)
- [Contributing](#contributing)
- [License](#license)

---

## Overview

This repository serves as a unified home for Java development and related JVM/companion technologies. The current collection features **30 standalone Java programs** that run independently with no external dependencies, making it straightforward to compile, inspect, and experiment with individual concepts.

As the repository grows, additional examples in Java-related languages and ecosystem tools can be added alongside the core Java collection.

---

## Repository Highlights

- **Zero external dependencies** — runs directly with the standard JDK.
- **Standalone architecture** — every Java program can be compiled and executed independently.
- **Progressive coverage** — spans beginner syntax to graph shortest paths and dynamic programming.
- **Interview-ready implementations** — includes both iterative and recursive approaches where applicable.
- **Extensible scope** — built to accommodate Java-related languages (JVM and companion stacks) over time.

---

## Program Catalog

### Basics & Math

| File | Description | Key Concepts |
| :--- | :--- | :--- |
| `FirstProgram.java` | Hello World, console output, and variables | Syntax, Printing, Data Types |
| `SecondProgram.java` | User input and basic arithmetic operations | `Scanner`, Operators |
| `ThirdProgram.java` | Even/Odd, Positive/Negative, and largest of three numbers | Conditionals, Comparisons |
| `FourthProgram.java` | Calculator implementation | `switch` Expression |
| `FifthProgram.java` | Multiplication table and prime number check | Loops, Number Theory |
| `SixthProgram.java` | String reversal, palindrome check, and vowel/consonant count | Strings, Character Processing |
| `Factorial.java` | Factorial calculation (iterative & recursive) | Loops, Recursion |
| `Fibonacci.java` | Fibonacci series generation (iterative & recursive) | Loops, Recursion |

### Arrays, Linked Lists, Stacks & Queues

| File | Description | Key Concepts |
| :--- | :--- | :--- |
| `MaxElementArray.java` | Finds maximum, minimum, and second-largest elements | Arrays, Single-pass Traversal |
| `InsertDeleteArray.java` | Inserts and deletes elements at specified indices | Arrays, Index Shifting |
| `InsertDeleteLinkedList.java` | Singly linked list insertion and deletion | Nodes, Pointers/References |
| `ReverseLinkedList.java` | Reverses a linked list (iterative & recursive) | Linked Lists, Recursion |
| `StackUsingLinkedList.java` | Stack implementation backed by a linked list | LIFO, Linked Lists |
| `EnqueueDequeue.java` | Circular queue with `enqueue`, `dequeue`, and `peek` | FIFO, Modulo Indexing |
| `InfixToPostfix.java` | Converts infix expressions to postfix notation | Stacks, Operator Precedence |
| `ValidParentheses.java` | Checks whether bracket expressions are balanced | Stacks, Strings |

### Sorting & Searching

| File | Description | Key Concepts |
| :--- | :--- | :--- |
| `BinarySearch.java` | Binary search (iterative & recursive) | Divide & Conquer, `O(log n)` |
| `BubbleInsertionSelectionSort.java` | Bubble, Insertion, and Selection Sort implementations | Comparison Sorts, `O(n²)` |
| `MergeSort.java` | Divide-and-conquer Merge Sort | Recursion, Stable Sort |
| `QuickSortPivotSelection.java` | Quick Sort supporting `FIRST`, `LAST`, `MIDDLE`, and `RANDOM` pivots | Partitioning, Pivot Strategy |
| `RadixSort.java` | Radix Sort powered by Counting Sort | Non-comparison Sort |

### Trees, Graphs & Dynamic Programming

| File | Description | Key Concepts |
| :--- | :--- | :--- |
| `BinarySearchTree.java` | BST insert, search, delete, and inorder traversal | Trees, Recursion |
| `GraphBfsDfs.java` | Undirected graph traversal using BFS and DFS | Graphs, Queues, Recursion |
| `DijkstraShortestPath.java` | Shortest path computation using `PriorityQueue` | Weighted Graphs, Greedy |
| `CherryPickup.java` | Cherry Pickup problem using 3D memoization | Dynamic Programming, Memoization |
| `KnapsackDP.java` | Classic 0/1 Knapsack optimization | Dynamic Programming, Tabulation |
| `LongestCommonSubsequence.java` | LCS length calculation with sequence reconstruction | Dynamic Programming, Backtracking |

### Core Java Concepts

| File | Description | Key Concepts |
| :--- | :--- | :--- |
| `OopsDemo.java` | Demonstrates core object-oriented programming pillars | Abstraction, Encapsulation, Inheritance, Polymorphism |
| `ExceptionHandlingDemo.java` | Structured error handling and custom exception classes | `try-catch-finally`, Custom Exceptions |
| `FileReadWriteDemo.java` | File reading and writing operations | `java.nio.file` (NIO.2) |

---

## Related Languages & Ecosystem

In addition to core Java, this repository is intended to cover Java-related languages and complementary technologies commonly used across the Java/JVM ecosystem (such as **Kotlin**, **Scala**, **Groovy**, **SQL**, or configuration/markup formats).

> **Note:** Update this section with a dedicated table or folder list as examples in additional languages are added to the repository.

---

## Prerequisites

- **JDK 14+** is required for modern syntax features such as `switch` expressions (used in `FourthProgram.java`).
- **JDK 17 LTS** or **JDK 21 LTS** is recommended.
- Any terminal or IDE (IntelliJ IDEA, VS Code, Eclipse, etc.).

Verify your Java installation:

```bash
java -version
javac -version
```

---

## Getting Started

### 1. Clone the repository

```bash
git clone <your-repo-url>
cd <your-repo-name>
```

### 2. Compile and run a program

```bash
javac ProgramName.java
java ProgramName
```

**Example:**

```bash
javac DijkstraShortestPath.java
java DijkstraShortestPath
```

### 3. Run directly without a separate compile step (JDK 11+)

```bash
java ProgramName.java
```

> **Tip:** To remove generated `.class` files after running:
> - **macOS / Linux:** `rm -f *.class`
> - **Windows (PowerShell):** `Remove-Item *.class`

---

## Project Structure

Currently, the repository uses a flat layout so each Java source file can be located and executed immediately:

```text
.
├── FirstProgram.java ... SixthProgram.java              # Language basics & strings
├── Factorial.java, Fibonacci.java                       # Math & recursion
├── MaxElementArray.java ... ValidParentheses.java       # Linear data structures
├── BinarySearch.java ... RadixSort.java                 # Searching & sorting
├── BinarySearchTree.java ... LongestCommonSubsequence.java  # Trees, graphs & DP
├── OopsDemo.java                                        # OOP pillars
├── ExceptionHandlingDemo.java                           # Exception handling
├── FileReadWriteDemo.java                               # File I/O (NIO.2)
└── README.md
```

---

## Contributing

Contributions are welcome—whether adding new Java programs, improving existing implementations, fixing bugs, or introducing examples in Java-related languages.

1. Fork the repository.
2. Create a feature branch (`git checkout -b feat/add-program-name`).
3. Ensure your code compiles cleanly and follows consistent naming and formatting conventions.
4. Update `README.md` with your new file and a brief description.
5. Commit your changes and open a Pull Request.

---

## License

Specify your repository's license here (for example, MIT License) and include a `LICENSE` file in the root directory.
