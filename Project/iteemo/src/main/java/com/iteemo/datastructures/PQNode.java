package com.iteemo.datastructures;

import com.iteemo.model.Item;


/**
 * Represents a node in the {@link LinkedPriorityQueue}.
 * Each node stores a key (priority), data (element), and a reference to the next node.
 * @param <E> the type of element stored in this node
 */
public class PQNode<E> {
    private int key;
    private E data;
    private PQNode<E> next;

    /**
     * Constructs a new PQNode.
     * @param key the priority key for this node
     * @param data the data element to be stored
     * @param next the next PQNode in the sequence
     */
    public PQNode(int key, E data, PQNode<E> next) {
        this.key = key;
        this.data = data;
        this.next = next;
    }

    /**
     * Returns the data element stored in this node.
     * @return the data element
     */
    public E getData() {
        return data;
    }

    /**
     * Returns the priority key of this node.
     * @return the key
     */
    public int getKey() {
        return key;
    }

    /**
     * Returns the next node in the priority queue.
     * @return the next PQNode, or null if this is the last node
     */
    public PQNode<E> getNext() {
        return next;
    }

    /**
     * Sets the next node in the priority queue.
     * @param newNext the PQNode to be set as the next node
     */
    public void setNext(PQNode<E> newNext) {
        next = newNext;
    }
}
