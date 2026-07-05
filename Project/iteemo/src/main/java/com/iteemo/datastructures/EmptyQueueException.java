package com.iteemo.datastructures;

import com.iteemo.model.Item;


/**
 * Custom exception for an empty queue.
 * Thrown by {@link LinkedPriorityQueue} operations when attempting to access elements from an empty queue.
 */
public class EmptyQueueException extends Exception {
    /**
     * Constructs a new EmptyQueueException with the specified detail message.
     * @param message the detail message.
     */
    public EmptyQueueException(String message) {
        super(message);
    }
}
