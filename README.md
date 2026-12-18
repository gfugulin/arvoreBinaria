# Binary Search Tree Lab

An educational Java implementation of an unbalanced binary search tree of distinct integers. A binary tree permits at most two children per node; this particular tree additionally keeps every left descendant smaller and every right descendant larger than its node.

## Contract

- `insert` and `remove` return whether the set changed. Duplicate inserts and removing a missing value return `false`.
- `contains`, `size`, and `isEmpty` query the tree. `inOrder` returns a new list in ascending order.
- Removing a node with two children replaces its value with the smallest value in its right subtree, then removes that successor.
- Insert, search, and removal take O(h), where h is the tree height: O(log n) for a balanced shape but O(n) in the worst case. An in-order traversal takes O(n) time and uses O(h) call-stack space plus O(n) for its result. A sufficiently deep tree can exhaust the stack during traversal. The tree does not self-balance and is not thread-safe.

## Run

Requires JDK 17 or newer. From the project directory:

```sh
javac -d out src/*.java tests/*.java
java -cp out Main
java -cp out BinarySearchTreeTest
```

The test runner uses explicit checks and a fixed-seed comparison against Java's `TreeSet` as a reference, not as the tree implementation. Generated `out` files need not be published.

## Learning roadmap

Draw the tree after each insertion, trace the three removal cases, and explain why in-order traversal is sorted. Later extensions could explore pre-order and post-order traversal, height, and balancing (AVL). These are not implemented yet.

## Attribution

This initial implementation, tests and documentation were materially assisted by OpenAI Codex. It is a starting point for learning and does not claim independent mastery.
