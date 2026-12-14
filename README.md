# University Coursework

Smaller projects from my Computer Science courses.

| Folder | Language | Description |
|---|---|---|
| [`java-array-list`](java-array-list) | Java | An array-based list built from scratch, used to manage students and their courses |
| [`assembly-bubble-sort`](assembly-bubble-sort) | x86 Assembly | Bubble sort with early exit and a swap counter |

## Java: Array List from scratch

An implementation of a list data structure without Java's built-in collections:

- `ListInterface`: the list operations (add, insert at position, remove, replace, get, contains, clear)
- `AList`: array-based implementation that shifts elements on insert and remove
- `Student` and `Course`: example classes; each student keeps its own `AList` of courses
- `SCESFinalProject`: demo program

```bash
cd java-array-list
javac *.java
java SCESFinalProject
```

## Assembly: Bubble Sort

Written in 16-bit x86 Assembly (MASM/TASM syntax, DOS). It:

- Sorts an array of 10 numbers with bubble sort
- Stops early if a pass makes no swaps
- Counts and prints the total number of swaps
- Prints numbers by converting them to decimal digits (`DIV` by 10 and the stack)

The file includes 5 test cases (sorted, reversed, random, duplicates, nearly sorted). Uncomment one to try it.

Run it in **emu8086** or **DOSBox** with MASM/TASM.
