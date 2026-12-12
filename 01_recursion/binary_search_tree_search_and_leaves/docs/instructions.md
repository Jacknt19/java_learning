# Praktikum – Recursive Binary Search Tree: Search and Count Leaves

**Difficulty:** comparable to Praktikum 4  
**Topics:** recursion, classes and objects, references, UML, base cases  
**Goal:** implement a binary search tree that supports insertion, searching, and counting leaves.

## 1. Description

A binary search tree consists of nodes. Each node stores one number and has at most two children. Smaller values belong to the left subtree, greater values to the right subtree. Equal values are ignored. The tree begins empty.

![Example binary search tree with eight nodes and four green leaf nodes](images/example-tree.svg)

Example insertion order: `40.0, 20.0, 60.0, 10.0, 30.0, 50.0, 70.0, 25.0`.

### Searching for a number

The `contains` method determines whether a number exists in the tree. Follow the binary search tree ordering rules recursively. Stop when the value is found or the required child does not exist.

![Searching for 25.0: the highlighted path visits 40, 20, 30 and 25](images/search-path.svg)

Searching for `25.0` visits `40.0 → 20.0 → 30.0 → 25.0` and returns `true`. Searching for `35.0` returns `false`.

### Counting leaves

A leaf is a node storing a value that has neither a left nor a right child. The root is also a leaf when it is the only node. An empty tree has no leaves.

In the example above, the leaves are `10.0`, `25.0`, `50.0`, and `70.0`. Therefore `countLeaves()` returns `4`. Count leaves recursively without collecting nodes into a list.

## 2. Class `BinarySearchTreeNode`

### Attributes

| Attribute | Type | Initial value |
| --- | --- | --- |
| `linkes` | `BinarySearchTreeNode` | `null` |
| `rechtes` | `BinarySearchTreeNode` | `null` |
| `zahl` | `Double` | `null` |

Use private attributes. The no-argument constructor has no functionality.

### Methods

| Method signature | Argument type | Return type | Purpose |
| --- | --- | --- | --- |
| `public BinarySearchTreeNode()` | None | Not applicable | Construct an empty node |
| `public void add(Double value)` | `Double` | `void` | Insert a value into this subtree recursively |
| `public boolean contains(Double value)` | `Double` | `boolean` | Search this subtree recursively |
| `public int countLeaves()` | None | `int` | Count leaves in this subtree recursively |

Requirements:

- `add`: store the number if the node is uninitialized; otherwise insert according to the binary search ordering rules. Ignore numerically equal values.
- `contains`: return `true` if the number occurs in this subtree, otherwise `false`. An uninitialized node (`zahl == null`) contains no numbers.
- `countLeaves`: return the number of leaves in this subtree. An uninitialized node contains zero leaves.
- All three operations must use recursion where traversal is required.

Tasks:

1. Model the class using a UML class diagram, including visibility, attributes, types and method signatures.
2. Implement the class according to the model and requirements.

## 3. Class `BinarySearchTree`

### Attributes

| Attribute | Type | Initial value |
| --- | --- | --- |
| `root` | `BinarySearchTreeNode` | `null` |

The attribute must be private. The no-argument constructor has no functionality.

### Methods

| Method signature | Argument type | Return type | Purpose |
| --- | --- | --- | --- |
| `public BinarySearchTree()` | None | Not applicable | Construct an empty tree |
| `public void add(Double value)` | `Double` | `void` | Insert a number into the tree |
| `public boolean contains(Double value)` | `Double` | `boolean` | Determine whether the tree contains a value |
| `public int countLeaves()` | None | `int` | Return the total number of leaves |

Requirements:

- Handle an empty tree correctly. Inserting into an empty tree creates the root; searching returns `false`, and counting leaves returns `0` until a value is inserted.
- Delegate operations to the root node where appropriate. Do not duplicate the node traversal logic in this class.
- Each tree instance must have its own root.

Tasks:

1. Model the class using a UML class diagram.
2. Combine the two class diagrams. Model the root and child relationships and their multiplicities.
3. Implement the class according to your UML model.

## 4. Test cases

The runnable demonstration is supplied in `src/Main.java`; automated tests are supplied in `test/BinarySearchTreeTest.java`. Do not change expected results to make tests pass.

![Additional test tree shapes: descending, ascending, empty and duplicate-only](images/test-trees.svg)

| Test | Insertion order | Expected leaves | Example searches |
| --- | --- | ---: | --- |
| Empty tree | None | 0 | `10.0 → false` |
| Single node | 10 | 1 | `10.0 → true`, `20.0 → false` |
| Multiple branches | 40, 20, 60, 10, 30, 50, 70, 25 | 4 | `25.0 → true`, `40.0 → true`, `35.0 → false` |
| Descending | 90, 75, 60, 45 | 1 | `45.0 → true`, `100.0 → false` |
| Ascending | 10, 20, 30, 40 | 1 | `40.0 → true`, `5.0 → false` |
| Duplicates | 10, 10, 10 | 1 | `10.0 → true`, `20.0 → false` |
| Negative and decimal | 0, -10.5, 10.5, -20.5, -5.5, 5.5, 7.5 | 3 | `-5.5 → true`, `7.5 → true`, `5.6 → false` |

The tests also check independent tree instances and direct operations on a node. These are behavioral tests, not a proof of the internal tree structure or that recursion was used; review the implementation and UML separately.

## 5. General requirements

- Use your own classes and `java.lang.Double` for the tree implementation. `System` is allowed for console output in `Main`. The supplied test harness uses standard Java testing utilities internally; you need not edit or learn them.
- Assume all input values are non-null, finite `Double` values. No additional input validation is required.
- Use recursion for insertion, searching, and leaf counting. Do not use arrays, lists, or loops to traverse the tree.
- Use suitable visibility modifiers and meaningful names. Do not introduce unnecessary attributes.
- Constructors do not perform insertion or other logic.
- Replace the temporary `UnsupportedOperationException` statements when implementing the methods.

## 6. Run the tests

Open a terminal in this exercise folder:

```sh
mkdir -p out
javac -d out src/*.java test/*.java
java -cp out Main
java -cp out BinarySearchTreeTest
```

Expected output from `Main` after implementation:

```text
Leaves: 4
Contains 25.0: true
Contains 40.0: true
Contains 35.0: false
```

The test program should report `Passed: 9/9` when all tests pass. Before implementation, the files compile but tests fail with TODO exceptions.

## 7. Completion checklist

- [ ] Model both classes and their relationships in UML.
- [ ] Implement insertion in both classes.
- [ ] Implement searching in both classes.
- [ ] Implement leaf counting in both classes.
- [ ] Run the demonstration and all automated tests.
- [ ] Explain the base cases and why each tree operation terminates.
