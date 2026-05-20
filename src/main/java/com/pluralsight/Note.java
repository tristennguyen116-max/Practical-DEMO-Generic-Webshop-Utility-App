package com.pluralsight;

public class Note {

    // Q1 — Why is method generic?: public static <T> void printList(ArrayList<T> items)
    // Because <T> is a type placeholder. When you call it with products, T becomes Product. With customers, T becomes Customer. One method, any type.

    // Q2 — Why does method need extends Identifiable?: public static <T extends Identifiable> T findById(ArrayList<T> items, int id)
    // Because we call item.getId() inside the method. Without the constraint, Java doesn't know if T has that method and refuses to compile. extends Identifiable guarantees it exists.

    // Q3 — What if Customer didn't implement Identifiable?
    // findById(customers, 3) would give a compile error — Java would say "Customer doesn't satisfy the T extends Identifiable requirement."

    // Q4 — Why is this better than writing three separate methods?:
    // findProductById(...)
    // findCustomerById(...)
    // findOrderById(...)
    // If you ever need to change the search logic (handle null IDs), you fix it in one place instead of three. Less code, less risk of bugs.

    // Q5 — What does Java know when you write this?: Product foundProduct = findById(products, 2)?
    // It knows the return type is Product — not just a generic Object. You can immediately call foundProduct.getName() etc. That's type safety.
}
