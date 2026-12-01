package org.example.models;

public class Repair {
    private int repairId;
    private int clientId;
    private int itemId;
    private String device;
    private double cost;
    private String status;
    private String note;


    public Repair(int repairId, int clientId, int itemId, String device, double cost, String status, String note) {
        this.repairId = repairId;
        this.clientId = clientId;
        this.itemId = itemId;
        this.device = device;
        this.cost = cost;
        this.status = status;
        this.note = note;
    }

    public int getRepairId() {
        return repairId;
    }

    public void setRepairId(int repairId) {
        this.repairId = repairId;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getDevice() {
        return device;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
