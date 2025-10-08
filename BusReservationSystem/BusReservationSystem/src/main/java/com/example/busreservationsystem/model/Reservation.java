package com.example.busreservationsystem.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.time.LocalDate;

/**
 * Represents a Reservation entity.
 * This model class links a Customer to a Bus for a specific seat booking.
 * It holds all details of a single reservation, including its status.
 * It uses JavaFX Properties for easy integration and data binding with the UI.
 */
public class Reservation {

    // Fields representing reservation data using JavaFX properties.
    private final IntegerProperty reservationId;
    private final IntegerProperty customerId; // Foreign key to the Customer object
    private final IntegerProperty busId;      // Foreign key to the Bus object
    private final IntegerProperty seatNumber;
    private final ObjectProperty<LocalDate> reservationDate;
    private final StringProperty status;      // e.g., "CONFIRMED", "CANCELLED", "WAITLISTED"

    /**
     * Default constructor.
     * Initializes a reservation with default empty/zero values.
     */
    public Reservation() {
        this(0, 0, 0, 0, null, null);
    }

    /**
     * Parameterized constructor to create a reservation with specific details.
     * @param reservationId The unique ID of the reservation.
     * @param customerId The ID of the customer making the reservation.
     * @param busId The ID of the bus being reserved.
     * @param seatNumber The specific seat number being reserved.
     * @param reservationDate The date the reservation was made.
     * @param status The current status of the reservation.
     */
    public Reservation(int reservationId, int customerId, int busId, int seatNumber, LocalDate reservationDate, String status) {
        this.reservationId = new SimpleIntegerProperty(reservationId);
        this.customerId = new SimpleIntegerProperty(customerId);
        this.busId = new SimpleIntegerProperty(busId);
        this.seatNumber = new SimpleIntegerProperty(seatNumber);
        this.reservationDate = new SimpleObjectProperty<>(reservationDate);
        this.status = new SimpleStringProperty(status);
    }

    // --- Getters, Setters, and Property Accessors ---

    // Reservation ID
    public int getReservationId() {
        return reservationId.get();
    }
    public IntegerProperty reservationIdProperty() {
        return reservationId;
    }
    public void setReservationId(int reservationId) {
        this.reservationId.set(reservationId);
    }

    // Customer ID
    public int getCustomerId() {
        return customerId.get();
    }
    public IntegerProperty customerIdProperty() {
        return customerId;
    }
    public void setCustomerId(int customerId) {
        this.customerId.set(customerId);
    }

    // Bus ID
    public int getBusId() {
        return busId.get();
    }
    public IntegerProperty busIdProperty() {
        return busId;
    }
    public void setBusId(int busId) {
        this.busId.set(busId);
    }

    // Seat Number
    public int getSeatNumber() {
        return seatNumber.get();
    }
    public IntegerProperty seatNumberProperty() {
        return seatNumber;
    }
    public void setSeatNumber(int seatNumber) {
        this.seatNumber.set(seatNumber);
    }

    // Reservation Date
    public LocalDate getReservationDate() {
        return reservationDate.get();
    }
    public ObjectProperty<LocalDate> reservationDateProperty() {
        return reservationDate;
    }
    public void setReservationDate(LocalDate reservationDate) {
        this.reservationDate.set(reservationDate);
    }

    // Status
    public String getStatus() {
        return status.get();
    }
    public StringProperty statusProperty() {
        return status;
    }
    public void setStatus(String status) {
        this.status.set(status);
    }
}