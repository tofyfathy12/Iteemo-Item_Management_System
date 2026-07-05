package com.iteemo.datastructures;

import com.iteemo.model.Item;


/**
 * Represents a node in a binary search tree.
 * Each node stores a key-value pair, height, and references to its parent, left child, and right child.
 * @param <TKey> the type of keys maintained by this node, must be comparable
 * @param <Value> the type of mapped values
 */
public class Node<TKey extends Comparable<TKey>, Value> {
    private int height;
    private TKey key;
    private Value value;
    private Node<TKey, Value> parent;
    private Node<TKey, Value> left;
    private Node<TKey, Value> right;

    /**
     * Constructs a new Node with the specified key and value.
     * Initializes height to 0 and parent, left, and right children to null.
     * @param key the key for this node
     * @param value the value associated with this node's key
     */
    public Node(TKey key, Value value) {
        this.height = 0;
        this.parent = this.left = this.right = null;
        this.key = key;
        this.value = value;
    }

    /**
     * Returns the key of this node.
     * @return the key
     */
    public TKey getKey() { return key; }

    /**
     * Returns the value of this node.
     * @return the value
     */
    public Value getValue() { return value; }

    /**
     * Sets the value of this node.
     * @param value the new value
     */
    public void setValue(Value value) { this.value = value; }

    /**
     * Checks if this node is a root node (has no parent).
     * @return true if this node is a root, false otherwise
     */
    public boolean isRoot() { return (this.parent == null); }

    /**
     * Returns the parent of this node.
     * @return the parent node, or null if this is the root
     */
    public Node<TKey, Value> getParent() { return this.parent; }

    /**
     * Sets the parent of this node.
     * @param newParent the new parent node
     */
    public void setParent(Node<TKey, Value> newParent) { this.parent = newParent; }

    /**
     * Returns the left child of this node.
     * @return the left child node, or null if there is no left child
     */
    public Node<TKey, Value> getLeft() { return this.left; }

    /**
     * Sets the left child of this node.
     * Also sets this node as the parent of the new left child if the child is not null.
     * @param left the new left child node
     */
    public void setLeft(Node<TKey, Value> left) {
        this.left = left;
        if (left != null) left.parent = this;
    }

    /**
     * Checks if this node has a left child.
     * @return true if this node has a left child, false otherwise
     */
    public boolean hasLeft() { return (this.left != null); }

    /**
     * Returns the right child of this node.
     * @return the right child node, or null if there is no right child
     */
    public Node<TKey, Value> getRight() { return this.right; }

    /**
     * Sets the right child of this node.
     * Also sets this node as the parent of the new right child if the child is not null.
     * @param right the new right child node
     */
    public void setRight(Node<TKey, Value> right) {
        this.right = right;
        if (right != null) right.parent = this;
    }

    /**
     * Checks if this node has a right child.
     * @return true if this node has a right child, false otherwise
     */
    public boolean hasRight() { return (this.right != null); }

    /**
     * Returns the height of this node.
     * @return the height
     */
    public int getHeight() { return this.height; }

    /**
     * Sets the height of this node.
     * @param newHeight the new height
     */
    public void setHeight(int newHeight) { this.height = newHeight; }
}
