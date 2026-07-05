package com.iteemo.datastructures;

import com.iteemo.model.Item;


/**
 * Implements a priority queue using a sorted singly linked list.
 * Elements are ordered by key (priority), with higher keys indicating higher priority.
 * This implementation maintains elements in descending order of priority.
 * @param <E> the type of elements stored in this priority queue
 */
public class LinkedPriorityQueue<E> implements IPriorityQueue<E> {
    private int queueSize = 0;
    private PQNode<E> head = null;

    /**
     * Checks if the priority queue is empty.
     * @return true if the queue contains no elements, false otherwise
     */
    public boolean isEmpty() {
        return (queueSize == 0);
    }

    /**
     * Returns the number of elements in the priority queue.
     * @return the size of the queue
     */
    public int size() {
        return queueSize;
    }

    /**
     * Inserts an element with a given key (priority) into the priority queue.
     * The queue maintains elements in descending order of keys.
     * @param k the key (priority) of the element to insert
     * @param e the element to insert
     */
    @Override
    public void insert(int k, E e) {
        PQNode<E> newPQNode = new PQNode<E>(k, e, null);
        if (head == null || k > head.getKey()) {
            newPQNode.setNext(head);
            head = newPQNode;
        } else {
            PQNode<E> current = head;
            while (current.getNext() != null && current.getNext().getKey() >= k) {
                current = current.getNext();
            }
            newPQNode.setNext(current.getNext());
            current.setNext(newPQNode);
        }
        queueSize++;
    }

    /**
     * Returns the element with the highest priority (maximum key) without removing it.
     * @return the element with the highest priority
     * @throws NullPointerException if the queue is empty (as head would be null).
     * A robust implementation would typically throw {@link EmptyQueueException}.
     */
    public E max() {
        return head.getData();
    }

    /**
     * Removes and returns the element with the highest priority (maximum key).
     * @return the element with the highest priority
     * @throws EmptyQueueException if the priority queue is empty
     */
    public E removeMax() throws EmptyQueueException {
        if (head != null) {
            E max = head.getData();
            head = head.getNext();
            queueSize--;
            return max;
        } else {
            throw new EmptyQueueException("Empty Queue");
        }
    }

    /**
     * Removes a specific data element from the priority queue.
     * This operation iterates through the queue to find and remove the element.
     * If multiple instances of the data exist with different keys, this removes the first one encountered
     * that matches the data via reference equality (==).
     * @param data the element to remove from the queue.
     */
    public void remove(E data) {
        PQNode<E> prev = null, cur = head;
        while (cur != null && cur.getData() != data) {
            prev = cur;
            cur = cur.getNext();
        }

        if (cur != null) {
            if (prev == null) {
                head = cur.getNext();
            } else {
                prev.setNext(cur.getNext());
            }
            cur.setNext(null);
            queueSize--;
        }
    }

    /**
     * Returns the head node of the priority queue's underlying linked list.
     * This is typically used for internal operations or specific use cases like iterating through the queue elements
     * in priority order.
     * @return the head PQNode of the queue
     */
    public PQNode<E> getHead() {
        return head;
    }
}
