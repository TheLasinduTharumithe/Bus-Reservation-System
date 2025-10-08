package com.example.busreservationsystem.service;

import com.example.busreservationsystem.dao.CustomerDAO;
import com.example.busreservationsystem.model.Customer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.EmptyStackException; // ### IMPORT ADDED HERE ###

/**
 * CustomerService provides the business logic for customer-related operations.
 * It acts as an intermediary between the controllers (UI layer) and the DAO (data layer),
 * enforcing business rules and coordinating data access.
 */
public class CustomerService {

    // The service layer depends on the DAO layer to handle database persistence.
    private final CustomerDAO customerDAO;

    // The stack ADT for handling customer history as per the assignment brief (P3, D3).
    private final CustomerHistoryStack customerHistoryStack;

    /**
     * Constructor initializes the dependencies (DAO and custom Stack).
     * This is a form of dependency injection.
     */
    public CustomerService() {
        this.customerDAO = new CustomerDAO();
        this.customerHistoryStack = new CustomerHistoryStack();
    }

    /**
     * Registers a new customer after performing validation.
     * @param customer The customer object to register.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerCustomer(Customer customer) {
        // --- Business Logic: Validation ---
        if (customer.getCustomerName() == null || customer.getCustomerName().trim().isEmpty() ||
                customer.getEmail() == null || customer.getEmail().trim().isEmpty()) {
            System.err.println("Validation failed: Customer name and email cannot be empty.");
            return false;
        }
        // More validation could be added here (e.g., email format, phone number format).

        // If validation passes, delegate persistence to the DAO.
        customerDAO.addCustomer(customer);
        return true;
    }

    /**
     * Retrieves all customers from the database.
     * @return A list of all customers.
     */
    public List<Customer> getAllCustomers() {
        return customerDAO.getAllCustomers();
    }

    /**
     * Retrieves all customers sorted by age in ascending order.
     * This fulfills the sorting requirement from the assignment brief (M2).
     * @return A new list of Customer objects sorted by age.
     */
    public List<Customer> getCustomersSortedByAge() {
        List<Customer> customers = customerDAO.getAllCustomers();
        // The sorting logic is implemented here in the service layer.
        customers.sort(Comparator.comparingInt(Customer::getAge));
        return customers;
    }

    /**
     * Retrieves customers from newest to oldest registration.
     * This fulfills the custom Stack ADT requirement (P3, D3).
     * It assumes the DAO returns customers from oldest to newest (the default DB order).
     * @return A list of customers in LIFO (Last-In, First-Out) order.
     */
    public List<Customer> getNewestToOldestCustomers() {
        List<Customer> oldestToNewest = customerDAO.getAllCustomers();

        // Use the Stack ADT to reverse the order.
        for (Customer customer : oldestToNewest) {
            customerHistoryStack.push(customer);
        }

        List<Customer> newestToOldest = new ArrayList<>();
        while (!customerHistoryStack.isEmpty()) {
            newestToOldest.add(customerHistoryStack.pop());
        }

        return newestToOldest;
    }

    /**
     * Safely peeks at the most recently added customer from the history stack.
     * @return The most recent Customer, or null if the list is empty.
     */
    public Customer peekMostRecentCustomer() {
        // First, load the history stack
        List<Customer> customers = customerDAO.getAllCustomers();
        if (customers.isEmpty()) {
            return null;
        }
        // Clear the stack before pushing new data to avoid duplicates
        while(!customerHistoryStack.isEmpty()) {
            customerHistoryStack.pop();
        }
        for (Customer customer : customers) {
            customerHistoryStack.push(customer);
        }

        // Now, safely peek the top element
        try {
            return customerHistoryStack.peek();
        } catch (EmptyStackException e) {
            return null;
        }
    }

    /**
     * Deletes a customer.
     * @param customerId The ID of the customer to delete.
     */
    public void deleteCustomer(int customerId) {
        // Could add business logic here, e.g., check if the customer has active reservations before deleting.
        customerDAO.deleteCustomer(customerId);
    }

    /**
     * Updates an existing customer.
     * @param customer The customer with updated information.
     */
    public void updateCustomer(Customer customer) {
        // You could add validation here if needed
        customerDAO.updateCustomer(customer);
    }
}