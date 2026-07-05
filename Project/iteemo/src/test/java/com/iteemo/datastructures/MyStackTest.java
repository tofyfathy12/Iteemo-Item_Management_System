package com.iteemo.datastructures;

import com.iteemo.model.Item;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MyStackTest {
    private MyStack<Integer> stack;

    @BeforeEach
    public void setUp() {
        stack = new MyStack<>();
    }

    @Test
    public void testPushAndPop() {
        stack.push(10);
        stack.push(20);
        
        assertEquals(2, stack.size());
        assertEquals(20, stack.pop());
        assertEquals(1, stack.size());
        assertEquals(10, stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testPeek() {
        stack.push(5);
        stack.push(15);
        
        assertEquals(15, stack.peek());
        assertEquals(2, stack.size()); // Peek shouldn't remove
    }

    @Test
    public void testEmptyStackExceptions() {
        assertTrue(stack.isEmpty());
        
        assertThrows(java.util.EmptyStackException.class, () -> {
            stack.pop();
        });
        
        assertThrows(java.util.EmptyStackException.class, () -> {
            stack.peek();
        });
    }
}
