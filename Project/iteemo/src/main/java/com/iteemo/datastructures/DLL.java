package com.iteemo.datastructures;

import com.iteemo.model.Item;


/**
 * Implements a doubly linked list (DLL).
 * Supports operations such as add, get, set, remove, and others.
 * @param <E> the type of elements stored in this list
 */
public class DLL<E> implements ILinkedList<E> {
    private DLLNode<E> head;
    private DLLNode<E> tail;
    private int size;

    /**
     * Constructs an empty doubly linked list.
     */
    public DLL() {
        this.head = this.tail = null;
        this.size = 0;
    }

    /**
     * Returns the head node of the list.
     * @return the head node, or null if the list is empty
     */
    public DLLNode<E> getHead() {
        return head;
    }

    /**
     * Returns the tail node of the list.
     * @return the tail node, or null if the list is empty
     */
    public DLLNode<E> getTail() {
        return tail;
    }

    /**
     * Inserts the specified element at the specified position in this list.
     * Shifts the element currently at that position (if any) and any subsequent elements to the right.
     * @param index the index at which the specified element is to be inserted
     * @param element the element to be inserted
     * @throws Error if the index is out of range (index &lt; 0 || index &gt; size())
     */
    public void add(int index, E element) {
        DLLNode<E> curr = head;
        if (index == 0) {
            DLLNode<E> newNode = new DLLNode<E>(element, head, null);
            if (curr != null) {
                curr.setPrev(newNode);
            }
            head = newNode;
            if (tail == null) {
                tail = newNode;
            }
            size++;
        } else if (index >= 0 && size > index && head != null) {
            for (int i = 0; i < index - 1; i++) {
                curr = curr.getNext();
            }
            DLLNode<E> newNode = new DLLNode<E>(element, curr.getNext(), curr);
            curr.setNext(newNode);
            DLLNode<E> nextNode = newNode.getNext();
            if (nextNode != null) {
                nextNode.setPrev(newNode);
            } else {
                tail = newNode;
            }
            size++;
        } else if (index > 0 && index == size) {
            add(element);
        } else {
            throw new Error("You Can't add at index " + index + " While The size of the list is " + size);
        }
    }

    /**
     * Appends the specified element to the end of this list.
     * @param element the element to be added to this list
     * @return the newly added DLLNode
     */
    public DLLNode<E> add(E element) {
        if (head == null) {
            DLLNode<E> newNode = new DLLNode<E>(element, null, null);
            head = newNode;
            tail = newNode;
            size++;
            return newNode;
        } else {
            DLLNode<E> newNode = new DLLNode<E>(element, null, tail);
            tail.setNext(newNode);
            tail = newNode;
            size++;
            return newNode;
        }
    }

    /**
     * Returns the element at the specified position in this list.
     * @param index the index of the element to return
     * @return the element at the specified position in this list
     * @throws Error if the index is out of range (index &lt; 0 || index &gt;= size())
     */
    public E get(int index) {
        DLLNode<E> curr = head;
        if (index >= 0 && size > index && head != null) {
            for (int i = 0; i < index; i++) {
                curr = curr.getNext();
            }
            return curr.getElement();
        } else {
            throw new Error("You Can't get element at index " + index + " While The size of the list is " + size);
        }
    }

    /**
     * Replaces the element at the specified position in this list with the specified element.
     * @param index the index of the element to replace
     * @param element the element to be stored at the specified position
     * @throws Error if the index is out of range (index &lt; 0 || index &gt;= size())
     */
    public void set(int index, E element) {
        DLLNode<E> curr = head;
        if (index >= 0 && size > index && head != null) {
            for (int i = 0; i < index; i++) {
                curr = curr.getNext();
            }
            curr.setElement(element);
        } else {
            throw new Error("You Can't set element at index " + index + " While The size of the list is " + size);
        }
    }

    /**
     * Removes all of the elements from this list.
     * The list will be empty after this call returns.
     */
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Returns true if this list contains no elements.
     * @return true if this list is empty, false otherwise
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Removes the element at the specified position in this list.
     * Shifts any subsequent elements to the left (subtracts one from their indices).
     * @param index the index of the element to be removed
     * @throws Error if the index is out of range (index &lt; 0 || index &gt;= size())
     */
    public void remove(int index) {
        DLLNode<E> curr = head;
        DLLNode<E> prev = null;
        if (head == null) {
            return;
        }
        if (index == 0) {
            head = head.getNext();
            if (head != null) {
                head.setPrev(null);
            } else {
                tail = null;
            }
            size--;
        } else if (index >= 0 && size > index && head != null) {
            for (int i = 0; i < index; i++) {
                prev = curr;
                curr = curr.getNext();
            }
            prev.setNext(curr.getNext());
            curr = curr.getNext();
            if (curr == null) {
                tail = prev;
            } else {
                curr.setPrev(prev);
            }
            size--;
        } else {
            throw new Error("You Can't remove element at index " + index + " While The size of the list is " + size);
        }
    }

    /**
     * Removes a specific node from the list by directly unlinking it.
     * This provides O(1) removal when the node reference is already known.
     * Properly handles head and tail updates.
     * @param node the DLLNode to remove from the list
     */
    public void removeNode(DLLNode<E> node) {
        if (node == null) return;

        DLLNode<E> prevNode = node.getPrev();
        DLLNode<E> nextNode = node.getNext();

        if (prevNode != null) {
            prevNode.setNext(nextNode);
        } else {
            head = nextNode;
        }

        if (nextNode != null) {
            nextNode.setPrev(prevNode);
        } else {
            tail = prevNode;
        }

        node.setPrev(null);
        node.setNext(null);
        size--;
    }

    /**
     * Returns the number of elements in this list.
     * @return the number of elements in this list
     */
    public int size() {
        return size;
    }

    /**
     * Returns a view of the portion of this list between the specified fromIndex, inclusive, and toIndex, inclusive.
     * The returned list is a new DLL containing copies of the elements from the original list.
     * @param fromIndex the low endpoint (inclusive) of the subList
     * @param toIndex the high endpoint (inclusive) of the subList
     * @return a new DLL representing the sublist
     * @throws Error if fromIndex or toIndex are out of range, or if fromIndex &gt; toIndex
     */
    public DLL<E> sublist(int fromIndex, int toIndex) {
        if (toIndex >= 0 && fromIndex >= 0 && fromIndex < size && toIndex < size && fromIndex <= toIndex) {
            DLL<E> subDll = new DLL<E>();
            DLLNode<E> curr = head;
            for (int i = 0; i < fromIndex; i++) {
                curr = curr.getNext();
            }
            for (int i = fromIndex; i <= toIndex; i++) {
                subDll.add(curr.getElement());
                curr = curr.getNext();
            }
            return subDll;
        } else {
            throw new Error("Can't create sublist");
        }
    }

    /**
     * Returns true if this list contains the specified element.
     * Uses reference equality (==) for comparison.
     * @param o element whose presence in this list is to be tested
     * @return true if this list contains the specified element
     */
    public boolean contains(E o) {
        DLLNode<E> curr1 = head;
        DLLNode<E> curr2 = tail;
        while (curr1 != null && curr2 != null && curr2 != curr1.getPrev()) {
            if (curr1.getElement() == o || curr2.getElement() == o) {
                return true;
            }
            curr1 = curr1.getNext();
            curr2 = curr2.getPrev();
        }
        return false;
    }

    /**
     * Prints the elements of the list to the console, enclosed in square brackets and separated by commas.
     * Example: [element1, element2, element3]
     */
    public void printList() {
        System.out.print('[');
        DLLNode<E> curr = head;
        while (curr != null) {
            System.out.print(curr.getElement());
            if (curr.getNext() != null) {
                System.out.print(", ");
            }
            curr = curr.getNext();
        }
        System.out.println(']');
    }
}
