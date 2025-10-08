package com.example.busreservationsystem.dao;

import com.example.busreservationsystem.model.Reservation;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

/**
 * ReservationDAO (Data Access Object) handles all database operations for the Reservation entity.
 * This class is the sole intermediary for all reservation data between the application and the database.
 */
public class ReservationDAO {

    /**
     * Adds a new reservation to the database.
     * @param reservation The Reservation object to be saved.
     */
    public void addReservation(Reservation reservation) {
        String sql = "INSERT INTO reservations(customer_id, bus_id, seat_number, reservation_date, status) VALUES(?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, reservation.getCustomerId());
            pstmt.setInt(2, reservation.getBusId());
            pstmt.setInt(3, reservation.getSeatNumber());
            // Convert java.time.LocalDate to java.sql.Date
            pstmt.setDate(4, Date.valueOf(reservation.getReservationDate()));
            pstmt.setString(5, reservation.getStatus());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding reservation: " + e.getMessage());
        }
    }

    /**
     * Retrieves all reservations for a specific customer.
     * @param customerId The ID of the customer.
     * @return A List of the customer's reservations.
     */
    public List<Reservation> getReservationsByCustomerId(int customerId) {
        List<Reservation> reservations = new ArrayList<>();
        String sql = "SELECT * FROM reservations WHERE customer_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, customerId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    reservations.add(mapResultSetToReservation(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching reservations by customer ID: " + e.getMessage());
        }
        return reservations;
    }

    /**
     * Updates the status of a specific reservation.
     * This is used for confirming or cancelling a reservation.
     * @param reservationId The ID of the reservation to update.
     * @param newStatus The new status (e.g., "CANCELLED").
     */
    public void updateReservationStatus(int reservationId, String newStatus) {
        String sql = "UPDATE reservations SET status = ? WHERE reservation_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newStatus);
            pstmt.setInt(2, reservationId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating reservation status: " + e.getMessage());
        }
    }

    /**
     * Retrieves all reservations from the database.
     * Useful for administrative reporting.
     * @return A list of all reservations.
     */
    public List<Reservation> getAllReservations() {
        List<Reservation> reservations = new ArrayList<>();
        String sql = "SELECT * FROM reservations";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                reservations.add(mapResultSetToReservation(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all reservations: " + e.getMessage());
        }
        return reservations;
    }


    /**
     * A helper method to prevent code duplication.
     * Maps a row from the ResultSet to a Reservation object.
     * @param rs The ResultSet containing the reservation data.
     * @return A populated Reservation object.
     * @throws SQLException If a database error occurs.
     */
    private Reservation mapResultSetToReservation(ResultSet rs) throws SQLException {
        return new Reservation(
                rs.getInt("reservation_id"),
                rs.getInt("customer_id"),
                rs.getInt("bus_id"),
                rs.getInt("seat_number"),
                // Convert java.sql.Date back to java.time.LocalDate
                rs.getDate("reservation_date").toLocalDate(),
                rs.getString("status")
        );
    }
    /**
     * Retrieves all confirmed reservations for a specific bus.
     * This is useful for checking how many seats are currently booked.
     * @param busId The ID of the bus.
     * @return A List of the bus's reservations.
     */
    public List<Reservation> getReservationsByBusId(int busId) {
        List<Reservation> reservations = new ArrayList<>();
        // The SQL query specifically looks for reservations for a given bus_id.
        String sql = "SELECT * FROM reservations WHERE bus_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, busId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    // Re-uses the existing helper method to create Reservation objects.
                    reservations.add(mapResultSetToReservation(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching reservations by bus ID: " + e.getMessage());
        }
        return reservations;
    }
}