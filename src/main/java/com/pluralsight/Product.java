package com.pluralsight;

public class Product implements Identifiable  {

    // Fields: the data each Product holds
    private int id;
    private String name;
    private double price;

    // Constructor: called when you do "new Product(1, "Keyboard", 89.99)"
    public Product(int id, String name, double price) {
        this.id = id;           // "this.id" = the field, "id" = the parameter
        this.name = name;
        this.price = price;
    }

    // Required by the Identifiable interface
    @Override
    public int getId() {
        return id;
    }

    // toString() controls what prints when you do System.out.println(product)
    @Override
    public String toString() {
        return "Product ID: " + id + ", Name: " + name + ", Price: €" + price;
    }
}

