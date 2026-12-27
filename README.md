<div align="center">

# Iteemo

**Custom Data Structures Item Management System**

CLI item management application built with Java 17, custom generic data structures, SQLite, and JUnit 5.

<p>
  <img src="https://img.shields.io/badge/Java-17-ED8B00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 17" />
  <img src="https://img.shields.io/badge/Maven-3.6+-C71A36?style=flat-square&logo=apachemaven&logoColor=white" alt="Maven 3.6+" />
  <img src="https://img.shields.io/badge/SQLite-3.46-003B57?style=flat-square&logo=sqlite&logoColor=white" alt="SQLite 3.46" />
  <img src="https://img.shields.io/badge/JUnit%205-5.10-25A162?style=flat-square&logo=junit5&logoColor=white" alt="JUnit 5.10" />
</p>

<p>
  <a href="#overview">Overview</a> ·
  <a href="#features">Features</a> ·
  <a href="#architecture">Architecture</a> ·
  <a href="#custom-data-structures">Data structures</a> ·
  <a href="#testing">Testing</a> ·
  <a href="#screenshots">Screenshots</a> ·
  <a href="#installation--running">Quick start</a>
</p>

</div>

## Overview

Iteemo is a software engineering portfolio project that demonstrates the practical application of custom-built data structures in a real-world scenario. While it functions as a comprehensive Item Management System, its primary purpose is to showcase object-oriented design, generic programming, and the implementation of classic data structures from scratch—without relying on Java's built-in `java.util.Collections` framework.

## Goals

- **Implement Data Structures from Scratch:** Build robust, generic implementations of a Doubly Linked List, self-balancing AVL Binary Search Tree, Stack, and Priority Queue.
- **Apply Object-Oriented Design:** Structure the application with clear interfaces (`ILinkedList`, `IBinarySearchTree`, etc.), encapsulation, and single-responsibility principles.
- **Demonstrate Generic Programming:** Use Java Generics (`<E>`, `<TKey, Value>`) to ensure type safety and reusability across all custom structures.
- **Build a Realistic Application:** Integrate these structures into an interactive console application that performs CRUD operations and persists data to a SQLite database.

## Design Principles

- **Implement core data structures from scratch.**
- **Separate business logic from persistence.**
- **Favor reusable components.**
- **Keep implementations generic where possible.**
- **Write maintainable, modular Java code.**

## Features

- **Item Management:** Create, read, update, and delete items with attributes like ID, name, description, category, and priority.
- **O(log n) Lookups:** Efficiently retrieve and update items by their unique ID using a custom AVL tree.
- **Priority-Based Viewing:** View items ordered by priority using a custom Priority Queue.
- **Undo Functionality:** Seamlessly undo the last item deletion using a custom Stack.
- **Data Persistence:** Load and save items to a SQLite database (`iteemo.db`).
- **Interactive CLI:** A robust console-based user interface with styled output and intuitive navigation.

## Architecture

**Application Flow:**
```mermaid
graph TD
    User --> ConsoleMenu
    ConsoleMenu --> ItemManager
    ItemManager --> CustomDataStructures[Custom Data Structures]
    CustomDataStructures -.-> SQLite
```

**Component Architecture:**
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

| Structure | Purpose | Implementation Details | Time Complexity (Key Ops) |
| :--- | :--- | :--- | :--- |
| **Doubly Linked List** | Ordered item traversal | `DLL<E>` implements `ILinkedList<E>`. Maintains `head`, `tail`, and `size`. Supports direct node removal for O(1) deletions. | Insert: O(1)<br>Delete (by node): O(1)<br>Search: O(n) |
| **AVL Binary Search Tree** | Fast item lookup by ID | `BinarySearchTree<K,V>` implements `IBinarySearchTree<K,V>`. Self-balances via left/right rotations on both insertion and deletion to guarantee logarithmic height. | Insert: O(log n)<br>Delete: O(log n)<br>Search: O(log n) |
| **Priority Queue** | Retrieve items based on importance | `LinkedPriorityQueue<E>` implements `IPriorityQueue<E>`. Backed by a sorted singly-linked list (`PQNode`). | Insert: O(n)<br>Peek Max: O(1)<br>Remove Max: O(1) |
| **Stack** | Undo functionality | `MyStack<E>` implements `IStack<E>`. Backed by a singly-linked list (`SNode`). | Push: O(1)<br>Pop: O(1)<br>Peek: O(1) |

## Design Decisions & Engineering Challenges

1. **AVL Balancing on Deletion:** 
   Standard BST deletion is straightforward, but maintaining AVL balance required implementing recursive height updates and rotation checks traveling back up the tree from the point of deletion.
2. **Encapsulation of Nodes:** 
   Initially, the `ItemManager` manipulated `DLLNode` pointers directly. This was refactored by adding a `removeNode(DLLNode<E>)` method to the `DLL` class, ensuring the linked list manages its own state and invariants (like `size`).
3. **Database Integration (Why SQLite?):**
   SQLite acts purely as the persistence layer. All searching, sorting, prioritization, and undo functionality rely entirely on the custom data structures implemented in memory. SQLite was chosen because it's a lightweight, embedded database that requires no server setup, allowing the project to focus entirely on software engineering and data structures rather than database administration.

## Testing

The project contains a comprehensive suite of JUnit 5 tests covering:
- **Data structure correctness:** Verification of AVL rotations, DLL pointer manipulation, and Queue/Stack LIFO/FIFO behaviors.
- **ItemManager functionality:** Ensuring accurate CRUD operations and interactions between data structures.
- **Undo operations:** Guaranteeing the stack accurately restores deleted states.
- **Edge cases:** Handling empty structures, invalid inputs, and duplicate additions.
- **Regression testing:** Preventing future changes from breaking core structural logic.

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

- **Command Pattern for Undo:** Implement a proper command pattern to allow unlimited undo/redo history.
- **Persistent Transaction History:** Save undo history across sessions.
- **Data Export:** Add JSON export/import functionality.
- **Graphical Interface:** Develop a desktop UI using JavaFX.
- **REST API:** Transition the backend to a Spring Boot REST API for web or mobile client support.
- **Scalability Enhancements:** Replace the `LinkedPriorityQueue` (which has O(n) insertion) with a custom **Min/Max Heap** backed by a dynamic array for O(log n) insertions, and implement a custom **HashMap** to cache frequent search queries.
- **Plugin Architecture:** Add support for external modules or dynamic item types.
- **Multi-user Support:** Add authentication and concurrent access handling.
