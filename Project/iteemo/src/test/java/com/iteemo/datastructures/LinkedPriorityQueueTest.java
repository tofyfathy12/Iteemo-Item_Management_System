package com.iteemo.datastructures;

import com.iteemo.model.Item;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LinkedPriorityQueueTest {
    private LinkedPriorityQueue<String> pq;

    @BeforeEach
    public void setUp() {
        pq = new LinkedPriorityQueue<>();
    }

    @Test
    public void testInsertAndMax() throws EmptyQueueException {
        pq.insert(1, "Low");
        pq.insert(5, "High");
        pq.insert(3, "Medium");
        
        assertEquals(3, pq.size());
        assertEquals("High", pq.max());
    }

    @Test
    public void testRemoveMax() throws EmptyQueueException {
        pq.insert(1, "Low");
        pq.insert(5, "High");
        pq.insert(3, "Medium");
        
        assertEquals("High", pq.removeMax());
        assertEquals("Medium", pq.removeMax());
        assertEquals("Low", pq.removeMax());
        assertTrue(pq.isEmpty());
    }

    @Test
    public void testRemoveSpecific() throws EmptyQueueException {
        String item1 = "A";
        String item2 = "B";
        String item3 = "C";
        
        pq.insert(10, item1);
        pq.insert(20, item2);
        pq.insert(5, item3);
        
        pq.remove(item2);
        
        assertEquals(2, pq.size());
        assertEquals(item1, pq.max()); // 10 is max now
    }

    @Test
    public void testEmptyQueueException() {
        assertThrows(EmptyQueueException.class, () -> {
            pq.removeMax();
        });
    }
}
