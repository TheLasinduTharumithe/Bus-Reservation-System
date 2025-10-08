package com.example.busreservationsystem.model;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.time.LocalTime;
import java.util.Objects;

/**
 * Represents a Bus entity.
 * This model class encapsulates all data related to a single bus,
 * such as its route, capacity, and fare.
 * It uses JavaFX Properties to enable seamless data binding with the UI.
 */
public class Bus {

    // Fields representing bus data, using JavaFX properties.
    private final IntegerProperty busId;
    private final StringProperty busNumber;
    private final IntegerProperty totalSeats;
    private final StringProperty startPoint;
    private final StringProperty endPoint;
    private final ObjectProperty<LocalTime> startTime;
    private final DoubleProperty fare;

    /**
     * Default constructor.
     */
    public Bus() {
        this(0, null, 0, null, null, null, 0.0);
    }

    /**
     * Parameterized constructor to create a bus with specific details.
     */
    public Bus(int busId, String busNumber, int totalSeats, String startPoint, String endPoint, LocalTime startTime, double fare) {
        this.busId = new SimpleIntegerProperty(busId);
        this.busNumber = new SimpleStringProperty(busNumber);
        this.totalSeats = new SimpleIntegerProperty(totalSeats);
        this.startPoint = new SimpleStringProperty(startPoint);
        this.endPoint = new SimpleStringProperty(endPoint);
        this.startTime = new SimpleObjectProperty<>(startTime);
        this.fare = new SimpleDoubleProperty(fare);
    }

    // --- Getters, Setters, and Property Accessors ---

    // Bus ID
    public int getBusId() {
        return busId.get();
    }
    public void setBusId(int busId) {
        this.busId.set(busId);
    }
    public IntegerProperty busIdProperty() {
        return busId;
    }

    // Bus Number
    public String getBusNumber() {
        return busNumber.get();
    }
    public void setBusNumber(String busNumber) {
        this.busNumber.set(busNumber);
    }
    public StringProperty busNumberProperty() {
        return busNumber;
    }

    // Total Seats
    public int getTotalSeats() {
        return totalSeats.get();
    }
    public void setTotalSeats(int totalSeats) {
        this.totalSeats.set(totalSeats);
    }
    public IntegerProperty totalSeatsProperty() {
        return totalSeats;
    }

    // Start Point
    public String getStartPoint() {
        return startPoint.get();
    }
    public void setStartPoint(String startPoint) {
        this.startPoint.set(startPoint);
    }
    public StringProperty startPointProperty() {
        return startPoint;
    }

    // End Point
    public String getEndPoint() {
        return endPoint.get();
    }
    public void setEndPoint(String endPoint) {
        this.endPoint.set(endPoint);
    }
    public StringProperty endPointProperty() {
        return endPoint;
    }

    // Start Time
    public LocalTime getStartTime() {
        return startTime.get();
    }
    public void setStartTime(LocalTime startTime) {
        this.startTime.set(startTime);
    }
    public ObjectProperty<LocalTime> startTimeProperty() {
        return startTime;
    }

    // Fare
    public double getFare() {
        return fare.get();
    }
    public void setFare(double fare) {
        this.fare.set(fare);
    }
    public DoubleProperty fareProperty() {
        return fare;
    }

    // --- Standard Object Methods (toString, equals, hashCode) ---

    @Override
    public String toString() {
        return "Bus{" +
                "busId=" + getBusId() +
                ", busNumber='" + getBusNumber() + '\'' +
                ", route=" + getStartPoint() + " to " + getEndPoint() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Bus bus = (Bus) o;
        // Two buses are considered equal if they have the same ID.
        return getBusId() == bus.getBusId();
    }

    @Override
    public int hashCode() {
        // The hash code should be based on the same property used in equals().
        return Objects.hash(getBusId());
    }
}