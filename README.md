# Iteemo: Custom Data Structures Portfolio Project

## Overview

Iteemo is a software engineering portfolio project that demonstrates the practical application of custom-built data structures in a real-world scenario. While it functions as a comprehensive Item Management System, its primary purpose is to showcase object-oriented design, generic programming, and the implementation of classic data structures from scratch—without relying on Java's built-in `java.util.Collections` framework.

## Goals

- **Implement Data Structures from Scratch:** Build robust, generic implementations of a Doubly Linked List, self-balancing AVL Binary Search Tree, Stack, and Priority Queue.
- **Apply Object-Oriented Design:** Structure the application with clear interfaces (`ILinkedList`, `IBinarySearchTree`, etc.), encapsulation, and single-responsibility principles.
- **Demonstrate Generic Programming:** Use Java Generics (`<E>`, `<TKey, Value>`) to ensure type safety and reusability across all custom structures.
- **Build a Realistic Application:** Integrate these structures into an interactive console application that performs CRUD operations and persists data to a SQLite database.

## Features

- **Item Management:** Create, read, update, and delete items with attributes like ID, name, description, category, and priority.
- **O(log n) Lookups:** Efficiently retrieve and update items by their unique ID using a custom AVL tree.
- **Priority-Based Viewing:** View items ordered by priority using a custom Priority Queue.
- **Undo Functionality:** Seamlessly undo the last item deletion using a custom Stack.
- **Data Persistence:** Load and save items to a SQLite database (`iteemo.db`).
- **Interactive CLI:** A robust console-based user interface with styled output and intuitive navigation.

## Architecture

```mermaid
graph TD
    UI[Main / ConsoleMenu] --> IM[ItemManager]
    IM --> DLL[DLL <br/> Sequential Access]
    IM --> BST[BinarySearchTree <br/> O log n Lookups]
    IM --> PQ[LinkedPriorityQueue <br/> Priority Ordering]
    IM --> STK[MyStack <br/> Undo Deletions]
    IM --> DB[ItemDBHandler]
    DB --> SQLite[(SQLite Database)]
```

## Custom Data Structures

The core of this project lies in the `com.iteemo` package, containing the following custom implementations:

| Structure | Implementation Details | Time Complexity (Key Ops) |
| :--- | :--- | :--- |
| **Doubly Linked List** | `DLL<E>` implements `ILinkedList<E>`. Maintains `head`, `tail`, and `size`. Supports direct node removal for O(1) deletions. | Insert: O(1)<br>Delete (by node): O(1)<br>Search: O(n) |
| **AVL Binary Search Tree** | `BinarySearchTree<K,V>` implements `IBinarySearchTree<K,V>`. Self-balances via left/right rotations on both insertion and deletion to guarantee logarithmic height. | Insert: O(log n)<br>Delete: O(log n)<br>Search: O(log n) |
| **Priority Queue** | `LinkedPriorityQueue<E>` implements `IPriorityQueue<E>`. Backed by a sorted singly-linked list (`PQNode`). | Insert: O(n)<br>Peek Max: O(1)<br>Remove Max: O(1) |
| **Stack** | `MyStack<E>` implements `IStack<E>`. Backed by a singly-linked list (`SNode`). | Push: O(1)<br>Pop: O(1)<br>Peek: O(1) |

## Design Decisions & Engineering Challenges

1. **AVL Balancing on Deletion:** 
   Standard BST deletion is straightforward, but maintaining AVL balance required implementing recursive height updates and rotation checks traveling back up the tree from the point of deletion.
2. **Encapsulation of Nodes:** 
   Initially, the `ItemManager` manipulated `DLLNode` pointers directly. This was refactored by adding a `removeNode(DLLNode<E>)` method to the `DLL` class, ensuring the linked list manages its own state and invariants (like `size`).
3. **Database Integration:**
   The SQLite database is used strictly for persistence between sessions. In-memory operations are performed entirely on the custom data structures to demonstrate their capabilities, rather than relying on SQL queries for lookups and sorting.

## Project Structure

The project has been refactored into a standard Maven layout with logical packages:

```text
Project/iteemo/
├── pom.xml
├── src/main/java/com/iteemo/
│   ├── Main.java                 # Entry point
│   ├── model/
│   │   └── Item.java             # Data model
│   ├── core/
│   │   ├── ItemManager.java      # Core orchestrator
│   │   └── IItemManager.java     
│   ├── ui/
│   │   └── ConsoleMenu.java      # CLI Interface
│   ├── db/
│   │   └── ItemDBHandler.java    # Persistence layer
│   └── datastructures/           # Custom Collections
│       ├── DLL.java / DLLNode.java
│       ├── BinarySearchTree.java / Node.java
│       ├── LinkedPriorityQueue.java
│       └── MyStack.java
└── src/test/java/com/iteemo/     # JUnit 5 Tests
```

## Screenshots

| Adding an Item | Viewing Items (Priority Queue) |
| :---: | :---: |
| ![Adding Item](Screenshots/Adding_New_Item_ID=19.png) | ![Viewing Items](Screenshots/Viewing_All_items.png) |

| Searching (AVL Tree) | Undoing Deletion (Stack) |
| :---: | :---: |
| ![Searching](Screenshots/searching_By_ID=3.png) | ![Undoing Deletion](Screenshots/Undoing_Last_Deletion.png) |

## Installation & Running

**Prerequisites:**
- Java 17 or higher
- Maven 3.6+

**Clone and Build:**
```bash
git clone https://github.com/tofyfathy12/Iteemo-Item_Management_System.git
cd Iteemo/Project/iteemo

# Compile the project and run tests
mvn clean install

# Run the application
mvn exec:java
```

## Future Improvements

- Replace the `LinkedPriorityQueue` (which has O(n) insertion) with a custom **Min/Max Heap** backed by a dynamic array for O(log n) insertions.
- Implement a custom **HashMap** to cache frequent search queries.
- Expand JUnit test coverage to include more edge cases for the AVL tree rotations.
