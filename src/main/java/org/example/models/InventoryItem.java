package org.example.models;

public class InventoryItem {
    private int itemId;
    private int quantity;
    private String name;
    private double cost;

    public InventoryItem(int itemId, int quantity, String name, double cost) {
        this.itemId = itemId;
        this.quantity = quantity;
        this.name = name;
        this.cost = cost;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }
}
