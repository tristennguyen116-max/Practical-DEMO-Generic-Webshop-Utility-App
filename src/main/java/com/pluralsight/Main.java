package com.pluralsight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // -------------------------------------------------------
        // TASK 2: Create the lists
        // ArrayList<Product> means: a list that can ONLY hold Products.
        // That's generics already — Java enforces what goes inside.
        // -------------------------------------------------------

        ArrayList<Product> products = new ArrayList<>();
        ArrayList<Customer> customers = new ArrayList<>();
        ArrayList<Order> orders = new ArrayList<>();
        ArrayList<Invoice> invoices = new ArrayList<>();

        // -------------------------------------------------------
        // TASK 2A: Add objects to each list
        // "new Product(id, name, price)" calls the constructor we wrote.
        // -------------------------------------------------------

        products.add(new Product(1, "Gaming Keyboard", 89.99));
        products.add(new Product(2, "Wireless Mouse", 39.99));
        products.add(new Product(3, "USB-C Hub", 49.99));

        customers.add(new Customer(1, "Goku", "goku@saiyanmail.com"));
        customers.add(new Customer(2, "Vegeta", "vegeta@saiyanmail.com"));
        customers.add(new Customer(3, "Bulma", "bulma@capsulecorp.com"));

        orders.add(new Order(1, "Gaming Keyboard", 2));
        orders.add(new Order(2, "USB-C Hub", 1));
        orders.add(new Order(3, "Wireless Mouse", 4));

        // Invoice Class Added
        invoices.add(new Invoice(1, "Goku", 179.98));
        invoices.add(new Invoice(2, "Vegeta", 49.99));
        invoices.add(new Invoice(3, "Bulma", 89.99));

        // -------------------------------------------------------
        // Task 2C: Print all lists using ONE generic method
        // printList() works on any ArrayList — products, customers, orders, invoices.
        // Java looks at the type you pass in and handles it automatically.
        // -------------------------------------------------------

        System.out.println("=== Products ===");
        printList(products);

        System.out.println("\n=== Customers ===");
        printList(customers);

        System.out.println("\n=== Orders ===");
        printList(orders);

        System.out.println("\n=== Invoices ===");
        printList(invoices);

        // -------------------------------------------------------
        // STEP D: Search by ID using ONE generic method
        // findById() also works on any list — as long as the class
        // implements Identifiable (so it has getId()).
        // Java also knows the RETURN TYPE from what you pass in:
        //   findById(products, 2) returns a Product, not just an Object.
        // -------------------------------------------------------

        System.out.println("\n=== Search Results ===");

        Product foundProduct = findById(products, 2);
        Customer foundCustomer = findById(customers, 3);
        Order foundOrder = findById(orders, 1);
        Invoice foundInvoice = findById(invoices, 2);

        System.out.println("Found product: " + foundProduct);
        System.out.println("Found customer: " + foundCustomer);
        System.out.println("Found order: " + foundOrder);
        System.out.println("Found invoice: " + foundInvoice);
    }

    // -------------------------------------------------------
    // TASK 3
    // GENERIC METHOD 1: printList
    //
    // <T> means: "T is a placeholder for any type"
    // ArrayList<T> means: a list of whatever T turns out to be
    //
    // When you call printList(products), Java replaces T with Product.
    // When you call printList(customers), Java replaces T with Customer.
    // One method, many types. No repetition.
    // -------------------------------------------------------

    public static <T> void printList(ArrayList<T> items) {
        if (items.isEmpty()) {
            System.out.println("No items found.");
            return; // Stop the method early if the list is empty
        }
        for (T item : items) {
            System.out.println(item); // This calls toString() on each object

            // Use it to print:
            // products
            // customers
            // orders
        }
    }

    // -------------------------------------------------------
    // TASK 4
    // GENERIC METHOD 2: findById
    //
    // <T extends Identifiable> means:
    //   T can be any type — BUT it must implement Identifiable.
    //   This is the constraint that lets us safely call item.getId().
    // Without "extends Identifiable", Java would say:
    //   "I don't know if T has a getId() method!" — compile error.
    // The return type is T, so Java knows:
    //   findById(products, 2) gives back a Product (not just Object).
    //   That's called type safety.
    // Returns null if nothing is found — always check for null when using the result!
    // -------------------------------------------------------

    public static <T extends Identifiable> T findById(ArrayList<T> items, int id) {
        for (T item : items) {
            if (item.getId() == id) {
                return item; // Found it — return immediately
            }
        }
        return null; // Not found

        // Use it to search for:
        // Product with ID 2
        // Customer with ID 3
        // Order with ID 1
    }
}

