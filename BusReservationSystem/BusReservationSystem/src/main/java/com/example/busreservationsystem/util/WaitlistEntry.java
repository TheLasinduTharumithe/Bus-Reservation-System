package com.example.busreservationsystem.util;

/**
 * A simple Plain Old Java Object (POJO) to represent a single entry in the waitlist queue.
 * It encapsulates the necessary information: which customer is waiting for which bus.
 * This class is used as the data type for items stored in the Queue ADT within the ReservationService.
 */
public class WaitlistEntry {

    private final int customerId;
    private final int busId;

    /**
     * Constructs a new WaitlistEntry.
     *
     * @param customerId The ID of the customer who is on the waitlist.
     * @param busId      The ID of the bus the customer is waiting for.
     */
    public WaitlistEntry(int customerId, int busId) {
        this.customerId = customerId;
        this.busId = busId;
    }

    /**
     * Gets the ID of the waiting customer.
     *
     * @return The customer's ID.
     */
    public int getCustomerId() {
        return customerId;
    }

    /**
     * Gets the ID of the bus being waited for.
     *
     * @return The bus's ID.
     */
    public int getBusId() {
        return busId;
    }

    @Override
    public String toString() {
        return "WaitlistEntry{" +
                "customerId=" + customerId +
                ", busId=" + busId +
                '}';
    }
}