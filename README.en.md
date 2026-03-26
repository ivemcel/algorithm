# Data Structures and Algorithms

This project systematically implements various classic data structures and algorithms, along with abundant LeetCode practice problems. All code is written in Java and serves as a valuable reference for learning data structures and algorithms.

## Project Structure

```
├── Array/              # Array-related implementations and problems
├── BST/                # Binary Search Tree
├── BinarySearch/       # Binary Search
├── DP/                 # Dynamic Programming
├── HashTable/          # Hash Table
├── LinearSearch/       # Linear Search
├── LinkedList/         # Linked List
├── Map/                # Map
├── MaxHeap/            # Max Heap and Priority Queue
├── Queue/              # Queue
├── RedBlackTree/       # Red-Black Tree
├── SegmentTree/        # Segment Tree
├── Sort/               # Sorting Algorithms
├── Stack/              # Stack
├── Trie/               # Trie
└── UnionFind/          # Union-Find
```

## Main Content

### Basic Data Structures
- **Array** - Dynamic array implementation
- **LinkedList** - Linked List (singly linked list, doubly linked list)
- **Stack** - Stack (array-based, linked list-based)
- **Queue** - Queue (array queue, circular queue, linked list queue)
- **Map** - Map (linked list implementation, BST implementation)

### Advanced Data Structures
- **BST** - Binary Search Tree
- **AVLTree** - AVL Balanced Tree
- **RBTree** - Red-Black Tree
- **MaxHeap** - Max Heap
- **SegmentTree** - Segment Tree
- **Trie** - Trie / Prefix Tree
- **UnionFind** - Union-Find

### Sorting Algorithms
- **SelectionSort** - Selection Sort
- **BubbleSort** - Bubble Sort
- **InsertionSort** - Insertion Sort
- **MergeSort** - Merge Sort
- **QuickSort** - Quick Sort
- **HeapSort** - Heap Sort

### Search Algorithms
- **LinearSearch** - Linear Search
- **BinarySearch** - Binary Search and its variants

### Algorithmic Techniques
- **DP** - Dynamic Programming problems
- **HashTable** - Hash Table applications

## LeetCode Problems Covered

The project includes solutions to numerous LeetCode problems across the following categories:

| Module | Problems |
|--------|----------|
| Array | 26, 27, 80, 189, 283, 438, 567, 76, etc. |
| Linked List | 19, 203, 206, 23, 25, 92, etc. |
| Binary Tree | 199, 257, 297, 1135, etc. |
| Binary Search | 4, 33, 34, 69, 74, 162, 378, etc. |
| Stack | 42, 84, 402, 496, etc. |
| Dynamic Programming | 97, 115, 516, 1143, etc. |

## Getting Started

### Compile and Run

```bash
# Navigate to the desired module directory, e.g., Array
cd Array

# Compile
javac -d out/production/Array src/*.java

# Run
java -cp out/production/Array Main
```

### Run in IDE

1. Open the project in IntelliJ IDEA or Eclipse
2. Each directory is an independent module project
3. Run the `Main` class within each module to view demonstrations

## Environment Requirements

- Java 8 or higher
- IntelliJ IDEA (recommended)

## Directory Structure

Each module follows a consistent structure:
- `src/` - Source code directory
- `out/` - Compiled output directory
- `lib/` - Dependency library directory (if any)

## Learning Recommendations

1. **Beginner Stage**: Start with LinearSearch, Array, and Sort
2. **Intermediate Stage**: Learn Linked List, Stack, Queue, Trees, etc.
3. **Advanced Stage**: Deepen understanding of Red-Black Trees, Segment Trees, Tries, Union-Find, etc.
4. **Practical Practice**: Reinforce knowledge through LeetCode problems

## License

This project is intended solely for learning and educational purposes.

## Contribution

Pull requests and issues are welcome to help improve this project.