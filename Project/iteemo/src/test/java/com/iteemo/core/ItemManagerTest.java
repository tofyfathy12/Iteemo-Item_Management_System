package com.iteemo.core;

import com.iteemo.model.Item;
import com.iteemo.datastructures.*;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.File;
import static org.junit.jupiter.api.Assertions.*;

public class ItemManagerTest {
    private ItemManager manager;
    private final String testDbName = "test_iteemo.db";

    @BeforeEach
    public void setUp() {
        // Use a test database file to avoid messing with real data
        // For testing, we might need a way to pass db filename, 
        // but ItemManager hardcodes "iteemo.db" in the constructor. 
        // Assuming we are just testing logic, the side effect is a local DB creation.
        // We'll clean it up after.
        manager = new ItemManager();
    }

    @AfterEach
    public void tearDown() {
        manager.closeDB();
        // Try to delete the hardcoded DB file created during test
        File dbFile = new File("iteemo.db");
        if (dbFile.exists()) {
            dbFile.delete();
        }
    }

    @Test
    public void testAddAndExists() {
        assertTrue(manager.addItem(false, 1, "Item1", "Desc1", "Cat1", 10));
        assertTrue(manager.itemExists(1));
        
        // Duplicate ID should fail
        assertFalse(manager.addItem(false, 1, "Item2", "Desc2", "Cat2", 5));
    }

    @Test
    public void testDeleteAndUndo() {
        manager.addItem(false, 1, "Item1", "Desc1", "Cat1", 10);
        manager.addItem(false, 2, "Item2", "Desc2", "Cat2", 5);
        
        assertTrue(manager.itemExists(1));
        manager.deleteItem(1);
        assertFalse(manager.itemExists(1));
        
        manager.undoLastDeletion();
        assertTrue(manager.itemExists(1));
    }

    @Test
    public void testSearchByName() {
        manager.addItem(false, 1, "Apple", "Fruit", "Food", 1);
        manager.addItem(false, 2, "Banana", "Fruit", "Food", 1);
        manager.addItem(false, 3, "Car", "Vehicle", "Transport", 2);
        
        DLL<Item> results = manager.searchItemByName("app");
        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals("Apple", results.get(0).getName());
        
        DLL<Item> noResults = manager.searchItemByName("xyz");
        assertNull(noResults);
    }
}
