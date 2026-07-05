package com.iteemo.model;

/**
 * Represents an item with an ID, name, description, category, and priority.
 * This class is used by the ItemManager to store item details.
 */
public class Item {
    private Integer ID;
    private String name, desc, category;
    private int priority;

    /**
     * Constructs a new Item.
     * @param id the unique identifier for the item
     * @param name the name of the item
     * @param desc a description of the item
     * @param category the category of the item
     * @param priority the priority of the item
     */
    public Item(Integer id, String name, String desc, String category, int priority) {
        this.ID = id;
        this.name = name;
        this.desc = desc;
        this.category = category;
        this.priority = priority;
    }

    /**
     * Gets the ID of the item.
     * @return the item's ID
     */
    public Integer getID() { return this.ID; }

    /**
     * Gets the name of the item.
     * @return the item's name
     */
    public String getName() { return this.name; }

    /**
     * Sets the name of the item.
     * @param newName the new name for the item
     */
    public void setName(String newName) { this.name = newName; }

    /**
     * Gets the description of the item.
     * @return the item's description
     */
    public String getDesc() { return this.desc; }

    /**
     * Sets the description of the item.
     * @param newDesc the new description for the item
     */
    public void setDesc(String newDesc) { this.desc = newDesc; }

    /**
     * Gets the category of the item.
     * @return the item's category
     */
    public String getCategory() { return this.category; }

    /**
     * Sets the category of the item.
     * @param newCategory the new category for the item
     */
    public void setCategory(String newCategory) { this.category = newCategory; }

    /**
     * Gets the priority of the item.
     * @return the item's priority
     */
    public int getPriority() { return this.priority; }

    /**
     * Sets the priority of the item.
     * @param newPriority the new priority for the item
     */
    public void setPriority(int newPriority) { this.priority = newPriority; }
}
