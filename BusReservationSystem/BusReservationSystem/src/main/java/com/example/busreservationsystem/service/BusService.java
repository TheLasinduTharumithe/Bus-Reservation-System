package com.example.busreservationsystem.service;

import com.example.busreservationsystem.dao.BusDAO;
import com.example.busreservationsystem.model.Bus;

import java.util.Collections;
import java.util.List;

/**
 * BusService provides the business logic for bus-related operations.
 * It acts as an intermediary between the controllers (UI layer) and the BusDAO (data layer),
 * enforcing business rules and coordinating data access.
 */
public class BusService {

    // The service layer holds a reference to the DAO to perform database operations.
    private final BusDAO busDAO;

    /**
     * Constructor initializes the BusDAO.
     */
    public BusService() {
        this.busDAO = new BusDAO();
    }

    /**
     * Registers a new bus after performing validation.
     * @param bus The Bus object to register.
     * @return true if registration is successful after validation, false otherwise.
     */
    public boolean registerBus(Bus bus) {
        // --- Business Logic: Validation ---
        if (bus.getTotalSeats() <= 0) {
            System.err.println("Validation failed: A bus must have a positive number of seats.");
            return false;
        }
        if (bus.getStartPoint() == null || bus.getEndPoint() == null ||
                bus.getStartPoint().trim().equalsIgnoreCase(bus.getEndPoint().trim())) {
            System.err.println("Validation failed: Start and end points must be different.");
            return false;
        }

        // If validation passes, delegate the save operation to the DAO.
        busDAO.addBus(bus);
        return true;
    }

    /**
     * Finds available buses for a given route.
     * @param startPoint The starting location.
     * @param endPoint The destination.
     * @return A list of available buses for the specified route.
     */
    public List<Bus> findAvailableBuses(String startPoint, String endPoint) {
        // --- Business Logic: Validation ---
        if (startPoint == null || startPoint.trim().isEmpty() ||
                endPoint == null || endPoint.trim().isEmpty()) {
            System.err.println("Validation failed: Start and end points cannot be empty.");
            return Collections.emptyList(); // Return an empty list if input is invalid
        }

        // Delegate the search operation to the DAO.
        return busDAO.findBusesByRoute(startPoint, endPoint);
    }

    /**
     * Retrieves all registered buses.
     * @return A list of all buses.
     */
    public List<Bus> getAllBuses() {
        return busDAO.getAllBuses();
    }

    /**
     * Deletes a bus from the system.
     * @param busId The ID of the bus to delete.
     */
    public void deleteBus(int busId) {
        // Future business logic could be added here, for example:
        // 1. Check if the bus has any upcoming scheduled reservations.
        // 2. If so, prevent deletion or notify an administrator.
        // For now, we delegate directly to the DAO.
        busDAO.deleteBus(busId);
    }
    public void updateBus(Bus bus) {
        // You could add validation here if needed
        busDAO.updateBus(bus);
    }
}