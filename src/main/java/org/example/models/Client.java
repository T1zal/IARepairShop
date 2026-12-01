package org.example.models;

public class Client {
    private int clientId;
    private String fname;
    private String phone;
    private String email;
    private String note;

    public Client(int clientId, String fname, String phone, String email, String note) {
        this.clientId = clientId;
        this.fname = fname;
        this.phone = phone;
        this.email = email;
        this.note = note;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
