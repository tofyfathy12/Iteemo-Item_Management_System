package com.iteemo.datastructures;

import com.iteemo.model.Item;


/**
 * Represents a node in a singly linked list used to implement a stack.
 * Each node stores data and a reference to the next node.
 * @param <E> the type of element stored in this node
 */
public class SNode<E> {
    private E data;
    private SNode<E> next;

    /**
     * Constructs a new SNode with the specified data and next node.
     * @param data the element to be stored in this node
     * @param next the next node in the list
     */
    public SNode(E data, SNode<E> next) {
        this.data = data;
        this.next = next;
    }

    /**
     * Returns the data stored in this node.
     * @return the data element
     */
    public E getData() {
        return data;
    }

    /**
     * Returns the next node in the list.
     * @return the next node, or null if this is the last node
     */
    public SNode<E> getNext() {
        return next;
    }

    /**
     * Sets the data stored in this node.
     * @param newData the new data element
     */
    public void setData(E newData) {
        data = newData;
    }

    /**
     * Sets the next node in the list.
     * @param newNext the new next node
     */
    public void setNext(SNode<E> newNext) {
        next = newNext;
    }
}
