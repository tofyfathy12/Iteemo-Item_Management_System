package com.iteemo.datastructures;

import com.iteemo.model.Item;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BinarySearchTreeTest {
    private BinarySearchTree<Integer, String> bst;

    @BeforeEach
    public void setUp() {
        bst = new BinarySearchTree<>();
    }

    @Test
    public void testInsertAndSize() {
        assertTrue(bst.isEmpty());
        assertEquals(0, bst.size());

        bst.insert(10, "A");
        bst.insert(5, "B");
        bst.insert(15, "C");

        assertFalse(bst.isEmpty());
        assertEquals(3, bst.size());
    }

    @Test
    public void testGetAndContains() {
        bst.insert(10, "A");
        bst.insert(5, "B");

        assertTrue(bst.contains(10));
        assertTrue(bst.contains(5));
        assertFalse(bst.contains(15));

        assertEquals("A", bst.get(10));
        assertEquals("B", bst.get(5));
        assertNull(bst.get(15));
    }

    @Test
    public void testUpdate() {
        bst.insert(10, "A");
        bst.update(10, "New_A");
        assertEquals("New_A", bst.get(10));
    }

    @Test
    public void testMinAndMax() {
        bst.insert(10, "A");
        bst.insert(5, "B");
        bst.insert(15, "C");
        bst.insert(2, "D");
        bst.insert(20, "E");

        assertEquals("D", bst.getMin()); // 2 is min key
        assertEquals("E", bst.getMax()); // 20 is max key
    }

    @Test
    public void testDelete() {
        bst.insert(10, "A");
        bst.insert(5, "B");
        bst.insert(15, "C");

        assertEquals(3, bst.size());
        
        bst.delete(5);
        assertEquals(2, bst.size());
        assertFalse(bst.contains(5));
        assertTrue(bst.contains(10));
        
        bst.delete(10);
        assertEquals(1, bst.size());
        assertFalse(bst.contains(10));
        assertEquals("C", bst.root().getValue());
    }

    @Test
    public void testAVLBalancing() {
        // Insert in ascending order to force left-rotations
        bst.insert(1, "A");
        bst.insert(2, "B");
        bst.insert(3, "C");
        
        // If AVL is working, 2 should be the root, 1 left, 3 right
        assertEquals(2, bst.root().getKey());
        assertEquals(1, bst.root().getLeft().getKey());
        assertEquals(3, bst.root().getRight().getKey());
        assertEquals(1, bst.height());
        
        // Insert more to force right-rotations
        bst.insert(0, "D");
        bst.insert(-1, "E");
        
        // Root should still be 2, left child should now be 0 (with -1 left, 1 right), right child 3
        assertEquals(2, bst.root().getKey());
        assertEquals(0, bst.root().getLeft().getKey());
        assertEquals(-1, bst.root().getLeft().getLeft().getKey());
        assertEquals(1, bst.root().getLeft().getRight().getKey());
    }
}
