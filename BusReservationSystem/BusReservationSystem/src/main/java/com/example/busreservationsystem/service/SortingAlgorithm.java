package com.example.busreservationsystem.service;

import com.example.busreservationsystem.model.Customer;
import java.util.List;

/**
 * Defines a common contract for all sorting algorithms used in the system.
 * This interface follows the Strategy Design Pattern, allowing different sorting
 * algorithms (e.g., Bubble Sort, Merge Sort) to be used interchangeably.
 *
 * This is created to fulfill the M2 criterion: "Compare the performance of two sorting algorithms."
 * Concrete classes like BubbleSort.java and MergeSort.java will implement this interface.
 */
public interface SortingAlgorithm {

    /**
     * Sorts the given list of customers in place, based on their age.
     *
     * @param customers The list of Customer objects to be sorted.
     */
    void sort(List<Customer> customers);

}