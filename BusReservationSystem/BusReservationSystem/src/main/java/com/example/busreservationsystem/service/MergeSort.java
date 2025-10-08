package com.example.busreservationsystem.service;

import com.example.busreservationsystem.model.Customer;
import java.util.ArrayList;
import java.util.List;

/**
 * A concrete implementation of the SortingAlgorithm interface using the Merge Sort method.
 *
 * This is a highly efficient, "divide and conquer" algorithm. It has a time complexity
 * of O(n log n) in all cases (best, average, and worst), making it much faster than
 * Bubble Sort for large datasets. Its main trade-off is its space complexity of O(n)
 * because it requires temporary lists to merge the sorted halves.
 */
public class MergeSort implements SortingAlgorithm {

    /**
     * Sorts the given list of customers by age using the Merge Sort algorithm.
     * This public method starts the recursive sorting process.
     *
     * @param customers The list of Customer objects to be sorted.
     */
    @Override
    public void sort(List<Customer> customers) {
        if (customers == null || customers.size() < 2) {
            return; // Already sorted
        }
        // Perform the sort and replace the contents of the original list
        List<Customer> sortedList = mergeSort(customers);
        customers.clear();
        customers.addAll(sortedList);
    }

    /**
     * The private, recursive method that implements the "divide and conquer" logic.
     * @param list The list (or sublist) to be sorted.
     * @return A new, sorted list.
     */
    private List<Customer> mergeSort(List<Customer> list) {
        // Base case: a list with 0 or 1 element is already sorted.
        if (list.size() < 2) {
            return list;
        }

        // 1. Divide: Find the middle of the list.
        int mid = list.size() / 2;
        List<Customer> leftHalf = new ArrayList<>(list.subList(0, mid));
        List<Customer> rightHalf = new ArrayList<>(list.subList(mid, list.size()));

        // 2. Conquer: Recursively sort both halves.
        List<Customer> sortedLeft = mergeSort(leftHalf);
        List<Customer> sortedRight = mergeSort(rightHalf);

        // 3. Combine: Merge the two sorted halves back together.
        return merge(sortedLeft, sortedRight);
    }

    /**
     * Merges two sorted sublists into a single sorted list.
     * @param leftHalf The sorted left sublist.
     * @param rightHalf The sorted right sublist.
     * @return The combined, fully sorted list.
     */
    private List<Customer> merge(List<Customer> leftHalf, List<Customer> rightHalf) {
        List<Customer> result = new ArrayList<>();
        int i = 0, j = 0; // Pointers for left and right halves

        // Compare elements from both halves and add the smaller one to the result
        while (i < leftHalf.size() && j < rightHalf.size()) {
            if (leftHalf.get(i).getAge() <= rightHalf.get(j).getAge()) {
                result.add(leftHalf.get(i));
                i++;
            } else {
                result.add(rightHalf.get(j));
                j++;
            }
        }

        // Add any remaining elements from the left or right half
        while (i < leftHalf.size()) {
            result.add(leftHalf.get(i));
            i++;
        }
        while (j < rightHalf.size()) {
            result.add(rightHalf.get(j));
            j++;
        }

        return result;
    }
}