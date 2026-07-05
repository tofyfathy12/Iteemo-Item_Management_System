package com.iteemo.datastructures;

import com.iteemo.model.Item;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DLLTest {
    private DLL<String> list;

    @BeforeEach
    public void setUp() {
        list = new DLL<>();
    }

    @Test
    public void testAddAndGet() {
        list.add("A");
        list.add("B");
        list.add("C");
        
        assertEquals(3, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }

    @Test
    public void testAddAtIndex() {
        list.add("A");
        list.add("C");
        list.add(1, "B");
        list.add(0, "Start");
        list.add(4, "End");
        
        assertEquals(5, list.size());
        assertEquals("Start", list.get(0));
        assertEquals("A", list.get(1));
        assertEquals("B", list.get(2));
        assertEquals("C", list.get(3));
        assertEquals("End", list.get(4));
    }

    @Test
    public void testSet() {
        list.add("A");
        list.set(0, "Z");
        assertEquals("Z", list.get(0));
    }

    @Test
    public void testRemove() {
        list.add("A");
        list.add("B");
        list.add("C");
        
        list.remove(1); // Remove "B"
        assertEquals(2, list.size());
        assertEquals("A", list.get(0));
        assertEquals("C", list.get(1));
        
        list.remove(0); // Remove "A"
        assertEquals("C", list.get(0));
        
        list.remove(0); // Remove "C"
        assertTrue(list.isEmpty());
    }

    @Test
    public void testRemoveNode() {
        DLLNode<String> nodeA = list.add("A");
        DLLNode<String> nodeB = list.add("B");
        DLLNode<String> nodeC = list.add("C");

        list.removeNode(nodeB);
        assertEquals(2, list.size());
        assertFalse(list.contains("B"));

        list.removeNode(nodeA);
        assertEquals("C", list.getHead().getElement());

        list.removeNode(nodeC);
        assertTrue(list.isEmpty());
    }

    @Test
    public void testContains() {
        list.add("X");
        list.add("Y");
        assertTrue(list.contains("X"));
        assertTrue(list.contains("Y"));
        assertFalse(list.contains("Z"));
    }

    @Test
    public void testClear() {
        list.add("A");
        list.clear();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }
}
