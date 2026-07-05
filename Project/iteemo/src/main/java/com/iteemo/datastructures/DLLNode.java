package com.iteemo.datastructures;

import com.iteemo.model.Item;


/**
 * Represents a node in a doubly linked list.
 * Each node stores an element and references to the next and previous nodes in the list.
 * @param <E> the type of element stored in this node
 */
public class DLLNode<E> {
    private E element;
    private DLLNode<E> next;
    private DLLNode<E> prev;

    /**
     * Constructs a new DLLNode with the specified data, next node, and previous node.
     * @param data the element to be stored in this node
     * @param n the next node in the list
     * @param p the previous node in the list
     */
    public DLLNode(E data, DLLNode<E> n, DLLNode<E> p) {
        element = data;
        next = n;
        prev = p;
    }

    /**
     * Returns the element stored in this node.
     * @return the element
     */
    public E getElement() { return element; }

    /**
     * Returns the next node in the list.
     * @return the next node, or null if this is the tail
     */
    public DLLNode<E> getNext() { return next; }

    /**
     * Returns the previous node in the list.
     * @return the previous node, or null if this is the head
     */
    public DLLNode<E> getPrev() { return prev; }

    /**
     * Sets the element stored in this node.
     * @param newElem the new element
     */
    public void setElement(E newElem) { element = newElem; }

    /**
     * Sets the next node in the list.
     * @param newNext the new next node
     */
    public void setNext(DLLNode<E> newNext) { next = newNext; }

    /**
     * Sets the previous node in the list.
     * @param newPrev the new previous node
     */
    public void setPrev(DLLNode<E> newPrev) { prev = newPrev; }
}
