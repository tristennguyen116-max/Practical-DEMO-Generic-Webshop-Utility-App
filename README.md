# Practical-DEMO-Generic-Webshop-Utility-App
Generic Webshop Utility App WIP
Utility App — Java Assignment
A beginner-friendly Java console application that demonstrates the power of Generics, Interfaces, and ArrayLists through a simple webshop simulation.

What This Project Does
This app manages three types of data — Products, Customers, and Orders — and uses generic methods to print and search through them without repeating code.

Project Structure
src/
├── Identifiable.java   → Interface (the contract every class must follow)
├── Product.java        → A product with id, name, and price
├── Customer.java       → A customer with id, name, and email
├── Order.java          → An order with id, productName, and quantity
├── Invoice.java        → Extension challenge: invoice with id, customerName, and amount
└── Main.java           → Entry point — runs everything

How to Run
Step 1 — Open the project in your IDE
Use IntelliJ IDEA or VS Code with the Java extension installed.
Step 2 — Create each file
Create the files in this order (each depends on the previous):

Identifiable.java
Product.java
Customer.java
Order.java
Invoice.java
Main.java

Step 3 — Run Main.java
Right-click Main.java and select Run, or click the green play button in IntelliJ.

Expected Output
=== Products ===
Product ID: 1, Name: Gaming Keyboard, Price: €89.99
Product ID: 2, Name: Wireless Mouse, Price: €39.99
Product ID: 3, Name: USB-C Hub, Price: €49.99

=== Customers ===
Customer ID: 1, Name: Goku, Email: goku@saiyanmail.com
Customer ID: 2, Name: Vegeta, Email: vegeta@saiyanmail.com
Customer ID: 3, Name: Bulma, Email: bulma@capsulecorp.com

=== Orders ===
Order ID: 1, Product: Gaming Keyboard, Quantity: 2
Order ID: 2, Product: USB-C Hub, Quantity: 1
Order ID: 3, Product: Wireless Mouse, Quantity: 4

=== Invoices ===
Invoice ID: 1, Customer: Goku, Amount: €179.98
Invoice ID: 2, Customer: Vegeta, Amount: €49.99
Invoice ID: 3, Customer: Bulma, Amount: €89.99

=== Search Results ===
Found product: Product ID: 2, Name: Wireless Mouse, Price: €39.99
Found customer: Customer ID: 3, Name: Bulma, Email: bulma@capsulecorp.com
Found order: Order ID: 1, Product: Gaming Keyboard, Quantity: 2
Found invoice: Invoice ID: 2, Customer: Vegeta, Amount: €49.99

Key Concepts Explained

Interface
Identifiable.java is an interface — not a class. It acts as a contract that says:

"Any class that uses me MUST have a getId() method."

javapublic interface Identifiable {
    int getId();
}
Generic Print Method
Instead of writing separate printProducts(), printCustomers(), and printOrders() methods, one method handles all types:
javapublic static <T> void printList(ArrayList<T> items)
<T> is a placeholder for any type. When you pass in products, T becomes Product. When you pass in customers, T becomes Customer.
Generic Search Method
javapublic static <T extends Identifiable> T findById(ArrayList<T> items, int id)
T extends Identifiable means T can be any type — as long as it implements Identifiable. This guarantees item.getId() can be safely called inside the method.

Why This Matters
Without GenericsWith GenericsWrite printProducts(), printCustomers(), printOrders()Write printList() onceWrite findProductById(), findCustomerById(), findOrderById()Write findById() onceFix bugs in 3 placesFix bugs in 1 placeAdd a new type → write new methodsAdd a new type → reuse existing methods

Adding a New Type (Extension Pattern)
To add a new type (like Invoice), you only need to:

Create the class and add implements Identifiable
Add a getId() method
Add a toString() method
The generic methods printList() and findById() work immediately — no changes needed.
