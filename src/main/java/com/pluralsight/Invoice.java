package com.pluralsight;

// Extension challenge class.
// Notice: we implement Identifiable exactly the same way.
// The generic methods printList() and findById() will work on this
// WITHOUT any changes to those methods. That's the whole point of generics!

public class Invoice implements Identifiable {

    private int id;
    private String customerName;
    private double amount;

    public Invoice(int id, String customerName, double amount) {
        this.id = id;
        this.customerName = customerName;
        this.amount = amount;
    }

    // Required by the Identifiable interface
    @Override
    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Invoice ID: " + id + ", Customer: " + customerName + ", Amount: €" + amount;
    }
}

