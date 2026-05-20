package com.pluralsight;

// An interface is a "contract" in Java.
// Any class that "implements" this interface MUST have a getId() method.
// This is what allows our generic findById() method to work later.

public interface Identifiable {
        int getId();

        // This interface says:
    // Every class that implements Identifiable must have a getId() method

    }

