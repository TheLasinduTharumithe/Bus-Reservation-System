package com.example.busreservationsystem.service;

import com.example.busreservationsystem.model.Customer;
import java.util.List;

/**
 * A concrete implementation of the SortingAlgorithm interface using the Bubble Sort method.
 *
 * This algorithm is simple but generally inefficient for large datasets,
 * with an average and worst-case time complexity of O(n^2).
 * It repeatedly steps through the list, compares adjacent elements (customers by age),
 * and swaps them if they are in the wrong order.
 */
public class BubbleSort implements SortingAlgorithm {

    /**
     * Sorts the given list of customers in place by age using the Bubble Sort algorithm.
     *
     * @param customers The list of Customer objects to be sorted.
     */
    @Override
    public void sort(List<Customer> customers) {
        if (customers == null || customers.size() < 2) {
            return; // Nothing to sort
        }

        int n = customers.size();
        boolean swapped;
        // Outer loop for each pass
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            // Inner loop for comparing and swapping adjacent elements
            // The largest element "bubbles up" to the end of the list in each pass
            for (int j = 0; j < n - i - 1; j++) {
                // Compare the age of adjacent customers
                if (customers.get(j).getAge() > customers.get(j + 1).getAge()) {
                    // Swap the elements if they are in the wrong order
                    Customer temp = customers.get(j);
                    customers.set(j, customers.get(j + 1));
                    customers.set(j + 1, temp);
                    swapped = true;
                }
            }
            // If no two elements were swapped by inner loop, then the list is sorted
            if (!swapped) {
                break;
            }
        }
    }
}