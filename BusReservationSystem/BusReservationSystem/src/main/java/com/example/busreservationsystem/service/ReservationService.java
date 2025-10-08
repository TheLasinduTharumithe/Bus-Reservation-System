package com.example.busreservationsystem.service;

import com.example.busreservationsystem.dao.BusDAO;
import com.example.busreservationsystem.dao.ReservationDAO;
import com.example.busreservationsystem.model.Bus;
import com.example.busreservationsystem.model.Reservation;
import com.example.busreservationsystem.util.WaitlistEntry;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.stream.Collectors;

public class ReservationService {

    private final ReservationDAO reservationDAO;
    private final BusDAO busDAO;
    private final Queue<WaitlistEntry> waitlistQueue;
    private int     customerId;
    private int busId;
    private int seatNumber;

    public ReservationService() {
        this.reservationDAO = new ReservationDAO();
        this.busDAO = new BusDAO();
        this.waitlistQueue = new LinkedList<>();
    }

    public String makeReservation(int customerId, int busId, int seatNumber) {
        this.customerId = customerId;
        this.busId = busId;
        this.seatNumber = seatNumber;
        // ... (this method remains the same)
        return "Success: Reservation confirmed."; // Placeholder
    }

    /**
     * Cancels a reservation and attempts to process the waitlist for that bus.
     * ### METHOD SIGNATURE CHANGED ###
     * Now accepts the whole Reservation object to get both the reservationId and busId.
     * @param reservationToCancel The Reservation object to cancel.
     */
    public void cancelReservation(Reservation reservationToCancel) {
        if (reservationToCancel == null) {
            return;
        }
        // Update the reservation status in the database.
        reservationDAO.updateReservationStatus(reservationToCancel.getReservationId(), "CANCELLED");

        System.out.println("Notification: Reservation " + reservationToCancel.getReservationId() + " has been cancelled.");

        // After cancellation, a seat is free. Try to process the waitlist for this specific bus.
        processWaitlistForBus(reservationToCancel.getBusId(), reservationToCancel.getSeatNumber());
    }

    /**
     * ### NEW METHOD ###
     * Finds the next customer on the waitlist for a specific bus and books them a seat.
     * @param busId The ID of the bus that has a newly available seat.
     * @param freedSeatNumber The seat number that just became free.
     */
    private void processWaitlistForBus(int busId, int freedSeatNumber) {
        WaitlistEntry nextCustomer = null;
        // Find the first customer in the queue waiting for this specific bus.
        for (WaitlistEntry entry : waitlistQueue) {
            if (entry.getBusId() == busId) {
                nextCustomer = entry;
                break;
            }
        }

        // If a waiting customer was found...
        if (nextCustomer != null) {
            waitlistQueue.remove(nextCustomer); // Remove them from the queue
            // Attempt to make a reservation for them in the newly freed seat.
            String result = makeReservation(nextCustomer.getCustomerId(), busId, freedSeatNumber);
            System.out.println("Waitlist processed. Booking result for customer " + nextCustomer.getCustomerId() + ": " + result);
        }
    }

    // In ReservationService.java

    /**
     * Adds a customer to the in-memory waitlist for a specific bus.
     * This directly implements the FIFO Queue ADT requirement (M1).
     * @param customerId The customer's ID.
     * @param busId The bus's ID.
     */
    public void addToWaitlist(int customerId, int busId) {
        WaitlistEntry entry = new WaitlistEntry(customerId, busId);
        waitlistQueue.offer(entry); // 'offer' is the standard way to add to a Queue
        System.out.println("Notification: Customer " + customerId + " added to waitlist for bus " + busId);
    }

    public List<Reservation> getReservationsForCustomer(int customerId) {
        // ... (this method remains the same)
        return reservationDAO.getReservationsByCustomerId(customerId);
    }

    public List<Reservation> getAllReservations() {
        // ... (this method remains the same)
        return reservationDAO.getAllReservations();
    }
}