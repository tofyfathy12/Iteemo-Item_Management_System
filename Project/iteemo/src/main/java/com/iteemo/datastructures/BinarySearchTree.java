package com.iteemo.datastructures;

import com.iteemo.model.Item;


/**
 * Implements a self-balancing binary search tree (AVL tree) data structure.
 * This implementation maintains balance through rotations on both insertion and deletion.
 * @param <TKey> the type of keys maintained by this tree, must be comparable
 * @param <Value> the type of mapped values
 */
public class BinarySearchTree<TKey extends Comparable<TKey>, Value> implements IBinarySearchTree<TKey, Value> {
    private Node<TKey, Value> root;
    private int size;

    /**
     * Constructs an empty binary search tree.
     */
    public BinarySearchTree() {
        this.root = null;
        this.size = 0;
    }

    /**
     * Returns the root node of the tree.
     * @return the root node, or null if the tree is empty
     */
    public Node<TKey, Value> root() { return root; }

    /**
     * Checks if the tree is empty.
     * @return true if the tree is empty, false otherwise
     */
    public boolean isEmpty() { return (root == null); }

    /**
     * Returns the number of nodes in the tree.
     * @return the size of the tree
     */
    public int size() { return size; }

    /**
     * Inserts a key-value pair into the tree.
     * If the key already exists, its value is updated.
     * The tree is rebalanced after insertion.
     * @param key the key to insert
     * @param value the value associated with the key
     */
    public void insert(TKey key, Value value) {
        root = insert(root, key, value);
        if (root != null) root.setParent(null);
    }

    /**
     * Private helper method to recursively insert a key-value pair into the subtree rooted at v.
     * Balances the subtree after insertion.
     * @param v the root of the current subtree
     * @param key the key to insert
     * @param value the value associated with the key
     * @return the new root of the balanced subtree
     */
    private Node<TKey, Value> insert(Node<TKey, Value> v, TKey key, Value value) {
        if (v == null) {
            size++;
            return new Node<TKey, Value>(key, value);
        }

        int cmp = key.compareTo(v.getKey());
        if (cmp == 0) {
            v.setValue(value);
            return v;
        } else if (cmp < 0) {
            v.setLeft(insert(v.getLeft(), key, value));
        } else {
            v.setRight(insert(v.getRight(), key, value));
        }

        updateNodeHeight(v);
        return balance(v);
    }

    /**
     * Recalculates the height of a single node based on its children's heights.
     * @param node the node to update
     */
    private void updateNodeHeight(Node<TKey, Value> node) {
        node.setHeight(1 + Math.max(height(node.getLeft()), height(node.getRight())));
    }

    /**
     * Balances the subtree rooted at the given node using AVL rotations.
     * @param node the root of the subtree to balance
     * @return the new root of the balanced subtree
     */
    private Node<TKey, Value> balance(Node<TKey, Value> node) {
        int bf = getBalance(node);

        // Left-heavy
        if (bf > 1) {
            if (getBalance(node.getLeft()) < 0) {
                // Left-Right case
                node.setLeft(rotateLeft(node.getLeft()));
            }
            // Left-Left case
            return rotateRight(node);
        }

        // Right-heavy
        if (bf < -1) {
            if (getBalance(node.getRight()) > 0) {
                // Right-Left case
                node.setRight(rotateRight(node.getRight()));
            }
            // Right-Right case
            return rotateLeft(node);
        }

        return node;
    }

    /**
     * Performs a left rotation on the subtree rooted at the given node.
     * @param node the root of the subtree to rotate
     * @return the new root of the rotated subtree
     */
    private Node<TKey, Value> rotateLeft(Node<TKey, Value> node) {
        Node<TKey, Value> rightChild = node.getRight();
        Node<TKey, Value> leftOfRight = rightChild.getLeft();

        rightChild.setLeft(node);
        node.setRight(leftOfRight);

        updateNodeHeight(node);
        updateNodeHeight(rightChild);

        rightChild.setParent(null);
        return rightChild;
    }

    /**
     * Performs a right rotation on the subtree rooted at the given node.
     * @param node the root of the subtree to rotate
     * @return the new root of the rotated subtree
     */
    private Node<TKey, Value> rotateRight(Node<TKey, Value> node) {
        Node<TKey, Value> leftChild = node.getLeft();
        Node<TKey, Value> rightOfLeft = leftChild.getRight();

        leftChild.setRight(node);
        node.setLeft(rightOfLeft);

        updateNodeHeight(node);
        updateNodeHeight(leftChild);

        leftChild.setParent(null);
        return leftChild;
    }

    /**
     * Calculates the balance factor of a given node.
     * The balance factor is the height of the left subtree minus the height of the right subtree.
     * @param node the node for which to calculate the balance factor
     * @return the balance factor, or 0 if the node is null
     */
    private int getBalance(Node<TKey, Value> node) {
        if (node == null) return 0;
        return height(node.getLeft()) - height(node.getRight());
    }

    /**
     * Returns the value associated with the minimum key in the tree.
     * @return the minimum value, or null if the tree is empty
     */
    public Value getMin() {
        Node<TKey, Value> minNode = min(root);
        return minNode == null ? null : minNode.getValue();
    }

    /**
     * Private helper method to find the node with the minimum key in the subtree rooted at the given node.
     * @param node the root of the subtree
     * @return the node with the minimum key, or null if the subtree is empty
     */
    private Node<TKey, Value> min(Node<TKey, Value> node) {
        if (node == null) return null;
        Node<TKey, Value> x = node;
        while (x.getLeft() != null) {
            x = x.getLeft();
        }
        return x;
    }

    /**
     * Returns the value associated with the maximum key in the tree.
     * @return the maximum value, or null if the tree is empty
     */
    public Value getMax() {
        Node<TKey, Value> maxNode = max(root);
        return maxNode == null ? null : maxNode.getValue();
    }

    /**
     * Private helper method to find the node with the maximum key in the subtree rooted at the given node.
     * @param node the root of the subtree
     * @return the node with the maximum key, or null if the subtree is empty
     */
    private Node<TKey, Value> max(Node<TKey, Value> node) {
        if (node == null) return null;
        Node<TKey, Value> x = node;
        while (x.getRight() != null) {
            x = x.getRight();
        }
        return x;
    }

    /**
     * Deletes the node with the specified key from the tree.
     * The tree is rebalanced after deletion.
     * @param key the key to delete
     */
    public void delete(TKey key) {
        root = delete(root, key);
        if (root != null) root.setParent(null);
    }

    /**
     * Private helper method to recursively delete the node with the specified key from the subtree rooted at v.
     * Balances the subtree after deletion.
     * @param v the root of the current subtree
     * @param key the key to delete
     * @return the root of the modified, balanced subtree
     */
    private Node<TKey, Value> delete(Node<TKey, Value> v, TKey key) {
        if (v == null) return null;

        int cmp = key.compareTo(v.getKey());
        if (cmp < 0) {
            v.setLeft(delete(v.getLeft(), key));
        } else if (cmp > 0) {
            v.setRight(delete(v.getRight(), key));
        } else {
            size--;
            if (v.getLeft() == null) return v.getRight();
            if (v.getRight() == null) return v.getLeft();
            // Node has two children: replace with in-order successor
            Node<TKey, Value> successor = min(v.getRight());
            // We need to increment size because the recursive delete of successor will decrement it
            size++;
            v.setRight(delete(v.getRight(), successor.getKey()));
            successor.setLeft(v.getLeft());
            successor.setRight(v.getRight());
            v = successor;
        }

        updateNodeHeight(v);
        return balance(v);
    }

    /**
     * Checks if the tree contains a node with the specified key.
     * @param key the key to search for
     * @return true if the key is found, false otherwise
     */
    public boolean contains(TKey key) {
        return contains(root, key);
    }

    /**
     * Private helper method to recursively search for a key in the subtree rooted at v.
     * @param v the root of the current subtree
     * @param key the key to search for
     * @return true if the key is found, false otherwise
     */
    private boolean contains(Node<TKey, Value> v, TKey key) {
        if (v == null) return false;
        int cmp = key.compareTo(v.getKey());
        if (cmp == 0) return true;
        else if (cmp < 0) return contains(v.getLeft(), key);
        else return contains(v.getRight(), key);
    }

    /**
     * Retrieves the value associated with the specified key.
     * @param key the key whose associated value is to be returned
     * @return the value associated with the key, or null if the key is not found or the tree is empty
     */
    public Value get(TKey key) {
        if (isEmpty()) return null;
        return get(root, key);
    }

    /**
     * Private helper method to recursively retrieve the value associated with a key in the subtree rooted at v.
     * @param v the root of the current subtree
     * @param key the key to search for
     * @return the value associated with the key, or null if the key is not found
     */
    private Value get(Node<TKey, Value> v, TKey key) {
        if (v == null) return null;
        int cmp = key.compareTo(v.getKey());
        if (cmp == 0) return v.getValue();
        else if (cmp < 0) return get(v.getLeft(), key);
        else return get(v.getRight(), key);
    }

    /**
     * Updates the value associated with the specified key.
     * If the key does not exist, this method does nothing.
     * @param key the key whose value is to be updated
     * @param value the new value
     */
    public void update(TKey key, Value value) {
        update(root, key, value);
    }

    /**
     * Private helper method to recursively update the value associated with a key in the subtree rooted at v.
     * @param v the root of the current subtree
     * @param key the key whose value is to be updated
     * @param value the new value
     */
    private void update(Node<TKey, Value> v, TKey key, Value value) {
        if (v != null) {
            int cmp = key.compareTo(v.getKey());
            if (cmp == 0) v.setValue(value);
            else if (cmp < 0) update(v.getLeft(), key, value);
            else update(v.getRight(), key, value);
        }
    }

    /**
     * Returns the height of the tree.
     * The height of an empty tree is -1. The height of a tree with one node is 0.
     * @return the height of the tree
     */
    public int height() { return height(this.root); }

    /**
     * Private helper method to get the height of a specific node.
     * The height of a null node is -1.
     * @param node the node whose height is to be determined
     * @return the height of the node
     */
    private int height(Node<TKey, Value> node) {
        if (node == null) return -1;
        return node.getHeight();
    }
}
