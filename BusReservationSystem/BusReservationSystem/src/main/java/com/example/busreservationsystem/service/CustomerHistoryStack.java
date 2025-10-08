package com.example.busreservationsystem.service;

import com.example.busreservationsystem.model.Customer;
import java.util.ArrayList;
import java.util.EmptyStackException;

/**
 * A custom implementation of a Stack Abstract Data Type (ADT) to manage Customer objects.
 * This class provides LIFO (Last-In, First-Out) functionality.
 *
 * It is created to fulfill assignment criteria:
 * - P3: To specify an ADT using an imperative definition.
 * - D3: To critically evaluate the complexity of this implemented ADT.
 *
 * It uses an ArrayList as the underlying data structure.
 */
public class CustomerHistoryStack {

    private final ArrayList<Customer> elements;

    /**
     * Constructs a new, empty stack.
     */
    public CustomerHistoryStack() {
        this.elements = new ArrayList<>();
    }

    /**
     * Pushes a customer onto the top of the stack.
     * Complexity: O(1) on average. The ArrayList may need to resize if its capacity is exceeded,
     * which is an O(n) operation, but this happens infrequently.
     *
     * @param customer The customer object to be pushed onto the stack.
     */
    public void push(Customer customer) {
        elements.add(customer);
    }

    /**
     * Removes and returns the customer at the top of the stack.
     * Complexity: O(1). Accessing the last element of an ArrayList is a constant-time operation.
     *
     * @return The customer at the top of the stack.
     * @throws EmptyStackException if the stack is empty.
     */
    public Customer pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return elements.remove(elements.size() - 1);
    }

    /**
     * Looks at the customer at the top of the stack without removing it.
     * Complexity: O(1). Accessing the last element is a constant-time operation.
     *
     * @return The customer at the top of the stack.
     * @throws EmptyStackException if the stack is empty.
     */
    public Customer peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return elements.get(elements.size() - 1);
    }

    /**
     * Tests if this stack is empty.
     * Complexity: O(1).
     *
     * @return true if and only if the stack contains no items; false otherwise.
     */
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    /**
     * Returns the number of customers in this stack.
     * Complexity: O(1).
     *
     * @return The number of customers in the stack.
     */
    public int size() {
        return elements.size();
    }
}